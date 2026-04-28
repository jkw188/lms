package com.jikang.lms.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.jikang.lms.domain.dto.ClassroomDto;
import com.jikang.lms.domain.entities.ClassroomEntity;
import com.jikang.lms.mappers.Mapper;

@Component
public class ClassroomMapperImpl implements Mapper<ClassroomEntity, ClassroomDto> {
    
    private final ModelMapper modelMapper;

    public ClassroomMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public ClassroomDto mapTo(ClassroomEntity classroomEntity) {
        return modelMapper.map(classroomEntity, ClassroomDto.class);
    }

    @Override
    public ClassroomEntity mapFrom(ClassroomDto classroomDto) {
        return modelMapper.map(classroomDto, ClassroomEntity.class);
    }

}
