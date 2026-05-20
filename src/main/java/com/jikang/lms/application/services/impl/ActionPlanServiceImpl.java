package com.jikang.lms.application.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jikang.lms.application.services.ActionPlanService;
import com.jikang.lms.domain.dto.ActionPlanDto;
import com.jikang.lms.domain.entities.ActionPlanEntity;
import com.jikang.lms.exceptions.ResourceNotFoundException;
import com.jikang.lms.mappers.Mapper;
import com.jikang.lms.repositories.ActionPlanRepository;

@Service
@Transactional
public class ActionPlanServiceImpl implements ActionPlanService {

    private final ActionPlanRepository actionPlanRepository;
    private final Mapper<ActionPlanEntity, ActionPlanDto> actionPlanMapper;

    public ActionPlanServiceImpl(
            ActionPlanRepository actionPlanRepository,
            Mapper<ActionPlanEntity, ActionPlanDto> actionPlanMapper) {
        this.actionPlanRepository = actionPlanRepository;
        this.actionPlanMapper = actionPlanMapper;
    }

    @Override
    public ActionPlanDto save(UUID id, ActionPlanDto actionPlanDto) {
        actionPlanDto.setId(id);
        ActionPlanEntity entity = actionPlanMapper.mapFrom(actionPlanDto);
        ActionPlanEntity saved = actionPlanRepository.save(entity);
        return actionPlanMapper.mapTo(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ActionPlanDto> findAll() {
        return ((List<ActionPlanEntity>) actionPlanRepository.findAll()).stream()
                .map(actionPlanMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ActionPlanDto> findAll(Pageable pageable) {
        return actionPlanRepository.findAll(pageable).map(actionPlanMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ActionPlanDto> findOne(UUID id) {
        return actionPlanRepository.findById(id).map(actionPlanMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean exists(UUID id) {
        return actionPlanRepository.existsById(id);
    }

    @Override
    public ActionPlanDto partialUpdate(UUID id, ActionPlanDto actionPlanDto) {
        return actionPlanRepository.findById(id).map(existing -> {
            Optional.ofNullable(actionPlanDto.getTitle()).ifPresent(existing::setTitle);
            Optional.ofNullable(actionPlanDto.getTargetQuantity()).ifPresent(existing::setTargetQuantity);
            Optional.ofNullable(actionPlanDto.getUnit()).ifPresent(existing::setUnit);
            Optional.ofNullable(actionPlanDto.getIsAchieved()).ifPresent(existing::setAchieved);
            
            ActionPlanEntity updated = actionPlanRepository.save(existing);
            return actionPlanMapper.mapTo(updated);
        }).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy kế hoạch hành động với ID: " + id));
    }

    @Override
    public void delete(UUID id) {
        if (!actionPlanRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không thể xóa. Không tìm thấy kế hoạch hành động ID: " + id);
        }
        actionPlanRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ActionPlanDto> getActionPlansByTeacher(UUID teacherId) {
        // Sử dụng hàm findByTeacher_Id đã có sẵn trong ActionPlanRepository
        return actionPlanRepository.findByTeacher_Id(teacherId).stream()
                .map(actionPlanMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    public ActionPlanDto markAsAchieved(UUID actionPlanId) {
        ActionPlanEntity actionPlan = actionPlanRepository.findById(actionPlanId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy kế hoạch hành động ID: " + actionPlanId));
        
        actionPlan.setAchieved(true); // Đánh dấu hoàn thành
        ActionPlanEntity saved = actionPlanRepository.save(actionPlan);
        return actionPlanMapper.mapTo(saved);
    }
}