package com.shoppy.user_service.service;

import com.shoppy.user_service.dto.SignUpRequestDto;
import com.shoppy.user_service.dto.SignUpResponseDto;
import jakarta.validation.Valid;

public interface UserService {

    SignUpResponseDto signUp(@Valid SignUpRequestDto dto);

    SignUpResponseDto adminSignUp(@Valid SignUpRequestDto dto);
}
