package com.tek.serviceuser.dto;

import com.tek.serviceuser.enums.Role;
import com.tek.serviceuser.enums.Status;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {
    private Integer userId;
    private String name;

    private String email;

    private String password;

    private String phone;

    private String username;
    private String address;

    private String userType;

    private String profileImage;
}
