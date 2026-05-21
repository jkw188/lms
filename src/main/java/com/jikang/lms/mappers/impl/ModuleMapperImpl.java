package com.jikang.lms.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.jikang.lms.domain.dto.ModuleDto;
import com.jikang.lms.domain.entities.ModuleEntity;
import com.jikang.lms.mappers.Mapper;

@Component
public class ModuleMapperImpl implements Mapper<ModuleEntity, ModuleDto> {
    final private ModelMapper modelMapper;

    public ModuleMapperImpl(final ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public ModuleDto mapTo(ModuleEntity moduleEntity) {
        return modelMapper.map(moduleEntity, ModuleDto.class);
    }

    @Override
    public ModuleEntity mapFrom(ModuleDto moduleDto) {
        return modelMapper.map(moduleDto, ModuleEntity.class);
    }
}
