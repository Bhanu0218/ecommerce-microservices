package com.shoppy.user_service.service.Impl;

import com.shoppy.user_service.dto.SignUpRequestDto;
import com.shoppy.user_service.dto.SignUpResponseDto;
import com.shoppy.user_service.entity.Role;
import com.shoppy.user_service.entity.User;
import com.shoppy.user_service.exceptions.ResourceNotFoundException;
import com.shoppy.user_service.repository.RoleRepository;
import com.shoppy.user_service.repository.UserRepository;
import com.shoppy.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public SignUpResponseDto signUp(SignUpRequestDto dto) {
        User user = User.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .build();

        Role role = roleRepository.findByRole("ROLE_"+ com.shoppy.user_service.enums.Role.USER.toString())
                .orElseThrow(() -> new ResourceNotFoundException("Role with name not found"));

        user.getRoles().add(role);
        User savedUser = userRepository.save(user);

        return SignUpResponseDto.builder()
                .success(true)
                .status("SUCCESS")
                .message("SignUp successful for user : " + savedUser.getUsername())
                .build();
    }

    @Override
    public SignUpResponseDto adminSignUp(SignUpRequestDto dto) {
        User user = User.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))
                .build();

        Role role = roleRepository.findByRole("ROLE_" + com.shoppy.user_service.enums.Role.ADMIN.toString())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));

        user.getRoles().add(role);

        User savedUser = userRepository.save(user);

        return SignUpResponseDto.builder()
                .status("SUCCESS")
                .success(true)
                .message("Signup Successful with username : " + savedUser.getUsername())
                .build();

    }

}
