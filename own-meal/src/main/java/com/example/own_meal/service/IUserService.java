package com.example.own_meal.service;

import com.example.own_meal.dto.*;
import com.example.own_meal.model.User;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.Authentication;

public interface IUserService {
    User show(String email);
    String addUserPersonal(UserPersonalDto userPersonalDto, Authentication authentication);

    String updateUserPersonal(UserPersonalDto userPersonalDto, Authentication authentication);

    String addUserMacro(UserMacroDto userMacroDto, Authentication authentication);

    String updateUserMacro(UserMacroDto userMacroDto, Authentication authentication);

    UserPersonalShowDto showUserPersonal(String username);

    UserMacroShowDto showUserMacro(String username);
    UserSettingDto getUserSettingDetails(Authentication authentication);

    UserSettingEditDto edit(UserSettingEditDto userSettingEditDto, Authentication authentication);
}
