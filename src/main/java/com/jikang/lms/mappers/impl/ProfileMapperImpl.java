package com.jikang.lms.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.jikang.lms.domain.dto.ProfileDto;
import com.jikang.lms.domain.entities.ProfileEntity;
import com.jikang.lms.mappers.Mapper;

@Component
public class ProfileMapperImpl implements Mapper<ProfileEntity, ProfileDto> {
    
    private final ModelMapper modelMapper;

    public ProfileMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public ProfileDto mapTo(ProfileEntity profileEntity) {
        return modelMapper.map(profileEntity, ProfileDto.class);
    }

    @Override
    public ProfileEntity mapFrom(ProfileDto profileDto) {
        return modelMapper.map(profileDto, ProfileEntity.class);
    }
}