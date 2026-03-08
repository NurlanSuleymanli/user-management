package com.nurlansuleymanli.spring.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserDto {

    @Size(min = 3 , max = 20)
    String username;

    @Email
    String email;

    @Size(min = 6)
    String password;

}
