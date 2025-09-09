package com.example.own_meal.service.impl;

import com.example.own_meal.authentication.*;
import com.example.own_meal.exception.ApiException;
import com.example.own_meal.exception.ErrorCode;
import com.example.own_meal.exception.MessageError;
import com.example.own_meal.model.Otp;
import com.example.own_meal.model.User;
import com.example.own_meal.repository.OtpRepository;
import com.example.own_meal.repository.UserRepository;
import com.example.own_meal.security.UserDetailService;
import com.example.own_meal.service.IAuthService;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
public class AuthService implements IAuthService {
    private String SIGNER_KEY = "xJTUVPssT2uOmsKKn7dmwi/ZuUg1b8ECkPuoSBYziE4ldzMBtSNkaftz1U372J/e";
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OtpRepository otpRepository;
    @Autowired
    private UserDetailService userDetailService;
    @Autowired
    private EmailService emailService;
//    @Autowired
//    private BCryptPasswordEncoder passwordEncoder;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);

    // Map tạm: key = email, value = User (chưa save vào DB)
    private final Map<String, User> pendingUsers = new ConcurrentHashMap<>();


    @Override
    public AuthenticationResponse authenticate(AuthenticationRequest authenticationRequest) {
        if (userRepository.count() == 0) {
            throw new ApiException(ErrorCode.UNAUTHENTICATION);
        }
        User user = userRepository.findByUsername(authenticationRequest.getUsername());
        UserDetails userDetails = userDetailService.loadUserByUsername(authenticationRequest.getUsername());
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        if (user == null || !passwordEncoder.matches(authenticationRequest.getPassword(), user.getPassword())) {
            throw new ApiException(ErrorCode.UNAUTHENTICATION);
        }
        return AuthenticationResponse.builder()
                .username(userDetails.getUsername())  // Sử dụng thông tin từ UserDetails
                .token(generateToken(user))    // Tạo token cho UserDetails
                .build();
    }

    private String generateToken(User user) {
        JWSHeader header = new JWSHeader(JWSAlgorithm.HS512);

        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                .subject(user.getUsername())
                .issuer("vhh.com")
                .issueTime(new Date())
                .expirationTime(new Date(Instant.now().plus(7, ChronoUnit.DAYS).toEpochMilli()))
                .build();

        Payload payload = new Payload(jwtClaimsSet.toJSONObject());
        JWSObject jwsObject = new JWSObject(header, payload);

        try {
            jwsObject.sign(new MACSigner(SIGNER_KEY.getBytes()));
            return jwsObject.serialize();
        } catch (JOSEException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean verifyJWT(String token)
            throws JOSEException, ParseException {
        JWSVerifier verifier = new MACVerifier(SIGNER_KEY.getBytes());
        SignedJWT signedJWT = SignedJWT.parse(token);
        Date expiryTime = signedJWT.getJWTClaimsSet().getExpirationTime();
        var verified = signedJWT.verify(verifier);
        return verified && expiryTime.after(new Date());
    }

    @Override
    public RegisterResponse register(RegisterRequest registerRequest) {
        // Kiểm tra xem email hoặc username đã tồn tại chưa
        if (userRepository.findByEmail(registerRequest.getEmail()) != null) {
            // Ném ngoại lệ nếu email đã tồn tại
            throw new MessageError("Email is already in use");
        }
        if (userRepository.findByUsername(registerRequest.getUsername()) != null) {
            // Ném ngoại lệ nếu username đã tồn tại
            throw new MessageError("Username is already in use");
        }
        Otp otp = otpRepository.findByEmailAndOtpCode(registerRequest.getEmail(), registerRequest.getCode());
        if (Objects.equals(otp.getEmail(), registerRequest.getEmail()) && Objects.equals(otp.getOtpCode(), registerRequest.getCode())) {
            User user = new User();
            user.setUsername(registerRequest.getUsername());
            user.setEmail(registerRequest.getEmail());
            // Mã hóa mật khẩu
            user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
            userRepository.save(user);

        } else {
            throw new MessageError("Invalid OTP");

        }
        // Lưu người dùng vào cơ sở dữ liệu
        return RegisterResponse.builder()
                .username(registerRequest.getUsername())
                .email(registerRequest.getEmail())
                .password(registerRequest.getPassword())
                .build();
    }

    public String sendOtp(String email) {
        // Sinh mã OTP
        String code = emailService.generateOTP();
        Otp otp = new Otp();
        otp.setEmail(email);
        otp.setOtpCode(code);
        otp.setExpiresAt(LocalDateTime.now().plusMinutes(5));
        otpRepository.save(otp);
        // Gửi mail
        emailService.sendOTPEmail(email, code);

        return code;
    }

    public String requestPasswordReset(String email) {
        // Lấy email người dùng từ Authentication (email của người đang đăng nhập)
//        String loggedInEmail = authentication.getName();
//        // Kiểm tra xem email từ request có khớp với email đang đăng nhập không
//        if (!loggedInEmail.equals(email)) {
//            return "You can only change the password for the logged-in account.";
//        }
        // Kiểm tra xem email có tồn tại trong hệ thống không
        User user = userRepository.findByEmail(email);
        if (user == null) {
            return "Email not found!";
        }
        // Tạo OTP và gửi qua email
        String code = emailService.generateOTP();
        emailService.sendOTPEmail(email, code);
        Otp otp = new Otp();
        otp.setEmail(email);
        otp.setOtpCode(code);
        otp.setExpiresAt(LocalDateTime.now().plusMinutes(5));
        otpRepository.save(otp);
        // Lưu OTP vào cơ sở dữ liệu (hoặc cache)
        return "OTP sent to your email. Please verify to reset your password.";
    }

    @Override
    public Boolean verifyOtp(String email, String code) {
        // Kiểm tra OTP
        Otp otp = otpRepository.findByEmailAndOtpCode(email, code);
        if (Objects.equals(otp.getEmail(), email) && Objects.equals(otp.getOtpCode(), code)) {
            return false; // OTP không hợp lệ hoặc đã hết hạn
        }
        return true; // OTP hợp lệ
    }

    public String changePassword(RequestPasswordReset requestPasswordReset) {
        // Kiểm tra người dùng có tồn tại và OTP đã được xác thực không
        User user = userRepository.findByEmail(requestPasswordReset.getEmail());
        user.setPassword(passwordEncoder.encode(requestPasswordReset.getPassword()));
        userRepository.save(user);
        return "Password changed successfully!";
    }
}
