package com.jikang.lms.application.services;

import java.util.UUID;

import com.jikang.lms.domain.entities.UserEntity;

public interface UserService {

    UserEntity saveUser(UUID id, UserEntity userEntity);
    
}
