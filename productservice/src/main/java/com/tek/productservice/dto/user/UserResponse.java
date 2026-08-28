package com.tek.productservice.dto.user;

import com.tek.productservice.enums.Role;
import com.tek.productservice.enums.Status;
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