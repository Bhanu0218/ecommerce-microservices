package com.shoppy.user_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponseDto {

    private String status;

    private String message;

    private Boolean success;

    private String token;
}
