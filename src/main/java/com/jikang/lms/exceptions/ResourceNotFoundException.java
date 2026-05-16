package com.jikang.lms.exceptions;

// Exception (Ngoại lệ) dùng khi không tìm thấy tài nguyên trong Database
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}