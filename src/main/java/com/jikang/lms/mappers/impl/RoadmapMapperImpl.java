package com.jikang.lms.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.jikang.lms.domain.dto.RoadmapDto;
import com.jikang.lms.domain.entities.RoadmapEntity;
import com.jikang.lms.mappers.Mapper;

@Component
public class RoadmapMapperImpl implements Mapper<RoadmapEntity, RoadmapDto> {
    
    private final ModelMapper modelMapper;

    public RoadmapMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public RoadmapDto mapTo(RoadmapEntity roadmapEntity) {
        return modelMapper.map(roadmapEntity, RoadmapDto.class);
    }

    @Override
    public RoadmapEntity mapFrom(RoadmapDto roadmapDto) {
        return modelMapper.map(roadmapDto, RoadmapEntity.class);
    }
}