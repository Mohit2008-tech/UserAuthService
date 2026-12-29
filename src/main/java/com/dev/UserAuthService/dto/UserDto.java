package com.dev.UserAuthService.dto;

import com.dev.UserAuthService.model.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {

    private Long id;
    private String email;
    private Role role;

}
