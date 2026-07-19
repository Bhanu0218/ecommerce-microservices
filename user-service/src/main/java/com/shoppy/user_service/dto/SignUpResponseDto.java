package com.shoppy.user_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SignUpResponseDto {

    private String status;

    private String message;

    private Boolean success;
}
