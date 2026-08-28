package com.tek.serviceuser.dto;

import com.tek.serviceuser.enums.Role;
import com.tek.serviceuser.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private Integer userId;

    private String name;

    private String email;

    private String phone;

    private String username;

    private String address;

    private Role role;

    private Status status;

    private String profileImage;
}