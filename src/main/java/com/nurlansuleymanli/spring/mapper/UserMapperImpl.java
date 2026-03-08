package com.nurlansuleymanli.spring.mapper;

import com.nurlansuleymanli.spring.dto.UserDto;
import com.nurlansuleymanli.spring.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserMapperImpl implements Mapper{
    @Override
    public UserEntity UserDtoToEntity(UserDto userDto) {
        return new UserEntity(userDto.getUsername(), userDto.getPassword(), userDto.getEmail());
    }
}
