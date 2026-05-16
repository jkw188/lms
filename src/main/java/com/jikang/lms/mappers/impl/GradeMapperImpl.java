package com.jikang.lms.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.jikang.lms.domain.dto.GradeDto;
import com.jikang.lms.domain.entities.GradeEntity;
import com.jikang.lms.mappers.Mapper;

@Component
public class GradeMapperImpl implements Mapper<GradeEntity, GradeDto> {
    final private ModelMapper modelMapper;

    public GradeMapperImpl(final ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public GradeDto mapTo(GradeEntity gradeEntity) {
        return modelMapper.map(gradeEntity, GradeDto.class);
    }

    @Override
    public GradeEntity mapFrom(GradeDto gradeDto) {
        return modelMapper.map(gradeDto, GradeEntity.class);
    }
}