package com.jikang.lms.application.services;

import java.util.List;
import java.util.UUID;

import com.jikang.lms.domain.dto.ActionPlanDto;

public interface ActionPlanService {
    
    ActionPlanDto createActionPlan(ActionPlanDto actionPlanDto);

    // Lấy danh sách mục tiêu của một giáo viên cụ thể
    List<ActionPlanDto> getActionPlansByTeacher(UUID teacherId);

    // Đánh dấu hoàn thành mục tiêu
    ActionPlanDto markAsAchieved(UUID actionPlanId);
}