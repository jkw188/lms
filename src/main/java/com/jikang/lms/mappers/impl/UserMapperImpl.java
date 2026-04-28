package com.jikang.lms.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component; // Khuyên dùng (Recommended)

import com.jikang.lms.domain.dto.UserDto;
import com.jikang.lms.domain.entities.UserEntity;
import com.jikang.lms.mappers.Mapper;

@Component
public class UserMapperImpl implements Mapper<UserEntity, UserDto> {
    
    private final ModelMapper modelMapper;

    public UserMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public UserDto mapTo(UserEntity userEntity) {
        return modelMapper.map(userEntity, UserDto.class);
    }

    @Override
    public UserEntity mapFrom(UserDto userDto) {
        return modelMapper.map(userDto, UserEntity.class);
    }
}