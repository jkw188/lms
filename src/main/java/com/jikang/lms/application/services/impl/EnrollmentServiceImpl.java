package com.jikang.lms.application.services.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jikang.lms.application.services.EnrollmentService;
import com.jikang.lms.domain.dto.EnrollmentDto;
import com.jikang.lms.domain.entities.ClassroomEntity;
import com.jikang.lms.domain.entities.EnrollmentEntity;
import com.jikang.lms.domain.entities.UserEntity;
import com.jikang.lms.exceptions.ResourceNotFoundException;
import com.jikang.lms.mappers.Mapper;
import com.jikang.lms.repositories.ClassroomRepository;
import com.jikang.lms.repositories.EnrollmentRepository;
import com.jikang.lms.repositories.UserRepository;

@Service
@Transactional
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final ClassroomRepository classroomRepository;
    private final UserRepository userRepository;
    private final Mapper<EnrollmentEntity, EnrollmentDto> enrollmentMapper;

    // Tiêm các phụ thuộc 
    public EnrollmentServiceImpl(
            EnrollmentRepository enrollmentRepository,
            ClassroomRepository classroomRepository,
            UserRepository userRepository,
            Mapper<EnrollmentEntity, EnrollmentDto> enrollmentMapper) {
        this.enrollmentRepository = enrollmentRepository;
        this.classroomRepository = classroomRepository;
        this.userRepository = userRepository;
        this.enrollmentMapper = enrollmentMapper;
    }


    // save method
    @Override
    public EnrollmentDto save(UUID id, EnrollmentDto enrollmentDto) {
        enrollmentDto.setId(id);
        EnrollmentEntity entity = enrollmentMapper.mapFrom(enrollmentDto);
        EnrollmentEntity saved = enrollmentRepository.save(entity);
        return enrollmentMapper.mapTo(saved);
    }

    // Find methods
    @Override
    @Transactional(readOnly = true)
    public List<EnrollmentDto> findAll() {
        return enrollmentRepository.findAll().stream()
                .map(enrollmentMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EnrollmentDto> findAll(Pageable pageable) {
        return enrollmentRepository.findAll(pageable).map(enrollmentMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EnrollmentDto> findOne(UUID id) {
        return enrollmentRepository.findById(id).map(enrollmentMapper::mapTo);
    }

    // exists by ID
    @Override
    @Transactional(readOnly = true)
    public boolean exists(UUID id) {
        return enrollmentRepository.existsById(id);
    }

    // partial update 
    @Override
    public EnrollmentDto partialUpdate(UUID id, EnrollmentDto enrollmentDto) {
        return enrollmentRepository.findById(id).map(existingEnrollment -> {
            Optional.ofNullable(enrollmentDto.getStatus()).ifPresent(existingEnrollment::setStatus);
            EnrollmentEntity updated = enrollmentRepository.save(existingEnrollment);
            return enrollmentMapper.mapTo(updated);
        }).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy lượt đăng ký học với ID: " + id));
    }

    // hard delete method
    @Override
    public void delete(UUID id) {
        if (!enrollmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không thể xóa. Không tìm thấy lượt đăng ký học ID: " + id);
        }
        enrollmentRepository.deleteById(id);
    }

    // Use case: generate enrollment 
    @Override
    public EnrollmentDto enrollWithCode(UUID studentId, String inviteCode) {
        ClassroomEntity classroom = classroomRepository.findByInviteCode(inviteCode)
                .orElseThrow(() -> new ResourceNotFoundException("Mã mời lớp học không hợp lệ: " + inviteCode));

        UserEntity student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy học sinh với ID: " + studentId));

        if (!"STUDENT".equalsIgnoreCase(student.getRole())) {
            throw new IllegalArgumentException("Chỉ người dùng có vai trò STUDENT mới được tham gia lớp học.");
        }

        if (enrollmentRepository.existsByClassroom_IdAndStudent_Id(classroom.getId(), studentId)) {
            throw new IllegalArgumentException("Học sinh này đã tham gia lớp học này từ trước.");
        }

        EnrollmentEntity enrollment = EnrollmentEntity.builder()
                .classroom(classroom)
                .student(student)
                .status("ENROLLED")
                .enrolledAt(LocalDateTime.now())
                .build();

        EnrollmentEntity saved = enrollmentRepository.save(enrollment);
        return enrollmentMapper.mapTo(saved);
    }

    // find list enrollments for a specific student
    @Override
    @Transactional(readOnly = true)
    public Page<EnrollmentDto> getStudentEnrollments(UUID studentId, Pageable pageable) {
        return enrollmentRepository.findByStudent_Id(studentId, pageable)
                .map(enrollmentMapper::mapTo);
    }

    // find list enrollments for a specific class
    @Override
    @Transactional(readOnly = true)
    public Page<EnrollmentDto> getClassroomStudents(UUID classId, Pageable pageable) {
        return enrollmentRepository.findByClassroom_IdAndStatus(classId, "ENROLLED", pageable)
                .map(enrollmentMapper::mapTo);
    }

    // update status method
    @Override
    public void updateEnrollmentStatus(UUID enrollmentId, String status) {
        EnrollmentEntity enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy lượt đăng ký học với ID: " + enrollmentId));
        
        enrollment.setStatus(status); 
        enrollmentRepository.save(enrollment);
    }
}