package com.jikang.lms.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.jikang.lms.domain.dto.ActionPlanDto;
import com.jikang.lms.domain.entities.ActionPlanEntity;
import com.jikang.lms.mappers.Mapper;

@Component
public class ActionPlanMapperImpl implements Mapper<ActionPlanEntity, ActionPlanDto> {
    
    private final ModelMapper modelMapper;

    public ActionPlanMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public ActionPlanDto mapTo(ActionPlanEntity actionPlanEntity) {
        return modelMapper.map(actionPlanEntity, ActionPlanDto.class);
    }

    @Override
    public ActionPlanEntity mapFrom(ActionPlanDto actionPlanDto) {
        return modelMapper.map(actionPlanDto, ActionPlanEntity.class);
    }
}