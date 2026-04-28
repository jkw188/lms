package com.jikang.lms.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.jikang.lms.domain.dto.LessonDto;
import com.jikang.lms.domain.entities.LessonEntity;
import com.jikang.lms.mappers.Mapper;

@Component
public class LessonMapperImpl implements Mapper<LessonEntity, LessonDto> {
    
    private final ModelMapper modelMapper;

    public LessonMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public LessonDto mapTo(LessonEntity lessonEntity) {
        return modelMapper.map(lessonEntity, LessonDto.class);
    }

    @Override
    public LessonEntity mapFrom(LessonDto lessonDto) {
        return modelMapper.map(lessonDto, LessonEntity.class);
    }
}