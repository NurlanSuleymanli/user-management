package com.nurlansuleymanli.spring.mapper;

import com.nurlansuleymanli.spring.dto.UserDto;
import com.nurlansuleymanli.spring.entity.UserEntity;

public interface Mapper {

     UserEntity UserDtoToEntity(UserDto userDto);


}
