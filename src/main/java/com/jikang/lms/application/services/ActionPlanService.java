package com.jikang.lms.application.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.jikang.lms.domain.dto.ActionPlanDto;

public interface ActionPlanService {
    ActionPlanDto save(UUID id, ActionPlanDto actionPlanDto);
    List<ActionPlanDto> findAll();
    Page<ActionPlanDto> findAll(Pageable pageable);
    Optional<ActionPlanDto> findOne(UUID id);
    boolean exists(UUID id);
    ActionPlanDto partialUpdate(UUID id, ActionPlanDto actionPlanDto);
    void delete(UUID id);

    List<ActionPlanDto> getActionPlansByTeacher(UUID teacherId);
    ActionPlanDto markAsAchieved(UUID actionPlanId);
}