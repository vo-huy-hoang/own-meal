package com.example.own_meal.controller;

import com.example.own_meal.dto.*;
import com.example.own_meal.model.User;
import com.example.own_meal.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private IUserService userService;

    @PostMapping("/create/personal")
    public ResponseEntity<String> createPersonal(@RequestBody UserPersonalDto userPersonalDto, Authentication authentication) {
        try {
            String result = userService.addUserPersonal(userPersonalDto, authentication);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error while creating personal info: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    @PutMapping("/edit/personal")
    public ResponseEntity<String> editPersonal(@RequestBody UserPersonalDto userPersonalDto, Authentication authentication) {
        try {
            String result = userService.updateUserPersonal(userPersonalDto, authentication);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error while editing personal info: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/view/personal")
    public ResponseEntity<UserPersonalShowDto> viewPersonal(Authentication authentication) {
        UserPersonalShowDto userPersonalShowDto = userService.showUserPersonal(authentication.getName());
        return new ResponseEntity<>(userPersonalShowDto, HttpStatus.OK);
    }
    @PostMapping("/create/macro")
    public ResponseEntity<String> createMacroPersonal(@RequestBody UserMacroDto userMacroDto, Authentication authentication) {
        try {
            String result = userService.addUserMacro(userMacroDto, authentication);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Error while creating macro info: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    @PutMapping("/edit/macro")
    public ResponseEntity<String> editMacroPersonal(@RequestBody UserMacroDto userMacroDto, Authentication authentication) {
        try {
            String result = userService.updateUserMacro(userMacroDto, authentication);
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Error while editing macro info: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/view/macro")
    public ResponseEntity<UserMacroShowDto> viewMacro(Authentication authentication) {
        UserMacroShowDto userMacroShowDto = userService.showUserMacro(authentication.getName());
        return new ResponseEntity<>(userMacroShowDto, HttpStatus.OK);
    }
    @GetMapping("/view/setting")
    public ResponseEntity<UserSettingDto> getUserSettingDetails(Authentication authentication) {
        UserSettingDto userSettingDto = userService.getUserSettingDetails(authentication);
        return new ResponseEntity<>(userSettingDto, HttpStatus.OK);
    }
    @PutMapping("/edit/setting")
    public ResponseEntity<UserSettingEditDto> editUserSetting(@RequestBody UserSettingEditDto userSettingEditDto, Authentication authentication) {
        try {
            UserSettingEditDto updatedUserSetting = userService.edit(userSettingEditDto, authentication);
            return new ResponseEntity<>(updatedUserSetting, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
}
