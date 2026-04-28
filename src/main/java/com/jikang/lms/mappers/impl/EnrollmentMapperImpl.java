package com.jikang.lms.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.jikang.lms.domain.dto.EnrollmentDto;
import com.jikang.lms.domain.entities.EnrollmentEntity;
import com.jikang.lms.mappers.Mapper;

@Component
public class EnrollmentMapperImpl implements Mapper<EnrollmentEntity, EnrollmentDto> {
    
    private final ModelMapper modelMapper;

    public EnrollmentMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public EnrollmentDto mapTo(EnrollmentEntity enrollmentEntity) {
        return modelMapper.map(enrollmentEntity, EnrollmentDto.class);
    }

    @Override
    public EnrollmentEntity mapFrom(EnrollmentDto enrollmentDto) {
        return modelMapper.map(enrollmentDto, EnrollmentEntity.class);
    }
}