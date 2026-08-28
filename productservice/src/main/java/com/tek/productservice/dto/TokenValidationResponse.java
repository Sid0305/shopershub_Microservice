package com.tek.productservice.dto;

import lombok.Data;

@Data
public class TokenValidationResponse {
    private Boolean valid;
    private String email;
    private String role;
}
