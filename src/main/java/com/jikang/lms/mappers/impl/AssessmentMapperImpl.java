package com.jikang.lms.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.jikang.lms.domain.dto.AssessmentDto;
import com.jikang.lms.domain.entities.AssessmentEntity;
import com.jikang.lms.mappers.Mapper;

@Component
public class AssessmentMapperImpl implements Mapper<AssessmentEntity, AssessmentDto> {
    
    private final ModelMapper modelMapper;

    public AssessmentMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public AssessmentDto mapTo(AssessmentEntity assessmentEntity) {
        return modelMapper.map(assessmentEntity, AssessmentDto.class);
    }

    @Override
    public AssessmentEntity mapFrom(AssessmentDto assessmentDto) {
        return modelMapper.map(assessmentDto, AssessmentEntity.class);
    }
}
