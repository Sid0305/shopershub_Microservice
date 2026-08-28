package com.tek.serviceuser.service;

import com.tek.serviceuser.dto.UserRequest;
import com.tek.serviceuser.dto.UserResponse;
import com.tek.serviceuser.enums.Role;

import java.util.List;

public interface UserService {
    UserResponse saveUser(UserRequest userRequest);

    List<UserResponse> fetchAllUsers();

    UserResponse getUserByEmail(String email);

    void deleteUser(String email);

    void approveVendor(String email);

    UserResponse updateUser(String email, UserRequest userRequest);

    String callPaymentService();



    UserResponse getUserById(Integer userId);
}
