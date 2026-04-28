package com.jikang.lms.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.jikang.lms.domain.dto.MaterialDto;
import com.jikang.lms.domain.entities.MaterialEntity;
import com.jikang.lms.mappers.Mapper;

@Component
public class MaterialMapperImpl implements Mapper<MaterialEntity, MaterialDto> {
    
    private final ModelMapper modelMapper;

    public MaterialMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public MaterialDto mapTo(MaterialEntity materialEntity) {
        return modelMapper.map(materialEntity, MaterialDto.class);
    }

    @Override
    public MaterialEntity mapFrom(MaterialDto materialDto) {
        return modelMapper.map(materialDto, MaterialEntity.class);
    }
}