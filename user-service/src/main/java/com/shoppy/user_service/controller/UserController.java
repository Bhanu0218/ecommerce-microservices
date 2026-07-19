package com.shoppy.user_service.controller;

import com.shoppy.user_service.dto.LoginRequestDto;
import com.shoppy.user_service.dto.LoginResponseDto;
import com.shoppy.user_service.dto.SignUpRequestDto;
import com.shoppy.user_service.dto.SignUpResponseDto;
import com.shoppy.user_service.service.UserService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    private final AuthenticationManager authenticationManager;

    private final Environment environment;

    @PostMapping("/signUp")
    public ResponseEntity<SignUpResponseDto> signUp(@Valid @RequestBody SignUpRequestDto requestDto) {
        SignUpResponseDto dto = userService.signUp(requestDto);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }

    @PostMapping("/admin/signUp")
    public ResponseEntity<SignUpResponseDto> adminSignUp(@Valid @RequestBody SignUpRequestDto dto) {
        SignUpResponseDto sign = userService.adminSignUp(dto);
        return ResponseEntity.ok(sign);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        String jwt = "";
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                loginRequestDto.getEmail(), loginRequestDto.getPassword()
        );

        Authentication authenticationResponse = authenticationManager.authenticate(authentication);

        if(authenticationResponse != null && authenticationResponse.isAuthenticated()) {
            if(environment != null) {
                String secret = environment.getProperty("JWT_SECRET");
                SecretKey secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
                jwt = Jwts.builder().issuer("Shoppy").subject("JWT Token")
                        .claim("username", authenticationResponse.getName())
                        .claim("authorities", authenticationResponse.getAuthorities()
                                .stream().map(GrantedAuthority::getAuthority).collect(Collectors.joining(","))
                        )
                        .issuedAt(new Date())
                        .expiration(new Date(new Date().getTime()+300000))
                        .signWith(secretKey)
                        .compact();
            }
        }
        return ResponseEntity.status(HttpStatus.OK).header("Authorization", jwt).body(new LoginResponseDto(
                "SUCCESS", "Login Success", true, jwt
        ));
    }
}
