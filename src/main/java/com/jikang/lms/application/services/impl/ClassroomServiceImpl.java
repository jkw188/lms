package com.jikang.lms.application.services.impl;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jikang.lms.application.services.ClassroomService;
import com.jikang.lms.domain.dto.ClassroomDto;
import com.jikang.lms.domain.entities.ClassroomEntity;
import com.jikang.lms.domain.entities.UserEntity;
import com.jikang.lms.exceptions.ResourceNotFoundException;
import com.jikang.lms.mappers.Mapper;
import com.jikang.lms.repositories.ClassroomRepository;
import com.jikang.lms.repositories.UserRepository;

@Service
@Transactional
public class ClassroomServiceImpl implements ClassroomService {

    private final ClassroomRepository classroomRepository;
    private final UserRepository userRepository;
    private final Mapper<ClassroomEntity, ClassroomDto> classroomMapper;
    
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom random = new SecureRandom();

    public ClassroomServiceImpl(
            ClassroomRepository classroomRepository,
            UserRepository userRepository,
            Mapper<ClassroomEntity, ClassroomDto> classroomMapper) {
        this.classroomRepository = classroomRepository;
        this.userRepository = userRepository;
        this.classroomMapper = classroomMapper;
    }

    @Override
    public ClassroomDto save(UUID id, ClassroomDto classroomDto) {
        classroomDto.setId(id);
        ClassroomEntity classroomEntity = classroomMapper.mapFrom(classroomDto);
        ClassroomEntity saved = classroomRepository.save(classroomEntity);
        return classroomMapper.mapTo(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClassroomDto> findAll() {
        return classroomRepository.findAll().stream()
                .map(classroomMapper::mapTo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ClassroomDto> findAll(Pageable pageable) {
        return classroomRepository.findAll(pageable).map(classroomMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClassroomDto> findOne(UUID id) {
        return classroomRepository.findByIdWithTeacher(id).map(classroomMapper::mapTo);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean exists(UUID id) {
        return classroomRepository.existsById(id);
    }

    @Override
    public ClassroomDto partialUpdate(UUID id, ClassroomDto classroomDto) {
        return classroomRepository.findById(id).map(classroomEntity -> {
            Optional.ofNullable(classroomDto.getName()).ifPresent(classroomEntity::setName);
            Optional.ofNullable(classroomDto.getSubject()).ifPresent(classroomEntity::setSubject);
            Optional.ofNullable(classroomDto.getFeePerSession()).ifPresent(classroomEntity::setFeePerSession);
            Optional.ofNullable(classroomDto.getStatus()).ifPresent(classroomEntity::setStatus);
            ClassroomEntity updated = classroomRepository.save(classroomEntity);
            return classroomMapper.mapTo(updated);
        }).orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy lớp học với ID: " + id));
    }

    @Override
    public void delete(UUID id) {
        if (!classroomRepository.existsById(id)) {
            throw new ResourceNotFoundException("Không thể xóa. Không tìm thấy lớp học ID: " + id);
        }
        classroomRepository.deleteById(id);
    }

    @Override
    public ClassroomDto createClassroom(ClassroomDto classroomDto, UUID teacherId) {
        UserEntity teacher = userRepository.findById(teacherId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy giáo viên với ID: " + teacherId));
        
        if (!"TEACHER".equalsIgnoreCase(teacher.getRole())) {
            throw new IllegalArgumentException("Người dùng phải là TEACHER để tạo lớp học.");
        }

        ClassroomEntity entity = classroomMapper.mapFrom(classroomDto);
        entity.setTeacher(teacher);
        entity.setStatus("ACTIVE");
        entity.setInviteCode(generateUniqueInviteCode());

        ClassroomEntity saved = classroomRepository.save(entity);
        return classroomMapper.mapTo(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ClassroomDto> getAllActiveClassrooms(Pageable pageable) {
        return classroomRepository.findAll(pageable)
                .map(classroomMapper::mapTo);
    }

    @Override
    public void archiveClassroom(UUID classId) {
        ClassroomEntity classroom = classroomRepository.findById(classId)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy lớp học với ID: " + classId));
        
        classroom.setStatus("ARCHIVED");
        classroom.setDeletedAt(LocalDateTime.now());
        classroomRepository.save(classroom);
    }

    private String generateUniqueInviteCode() {
        String code;
        do {
            StringBuilder sb = new StringBuilder(6);
            for (int i = 0; i < 6; i++) {
                sb.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
            }
            code = sb.toString();
        } while (classroomRepository.findByInviteCode(code).isPresent());
        return code;
    }
}