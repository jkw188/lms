package com.jikang.lms.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jikang.lms.domain.entities.UserEntity;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, UUID> {
    
    // Tìm người dùng qua email (Dùng cho quá trình Đăng nhập / Authentication)
    Optional<UserEntity> findByEmail(String email);
    
    // Kiểm tra xem email đã tồn tại chưa (Dùng cho quá trình Đăng ký / Registration)
    boolean existsByEmail(String email);
}