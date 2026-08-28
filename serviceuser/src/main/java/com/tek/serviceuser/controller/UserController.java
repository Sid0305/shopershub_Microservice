package com.tek.serviceuser.controller;

import com.tek.serviceuser.commons.CommonResponse;
import com.tek.serviceuser.dto.UserRequest;
import com.tek.serviceuser.dto.UserResponse;
import com.tek.serviceuser.enums.Role;
import com.tek.serviceuser.service.UserService;
import com.tek.serviceuser.utility.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    @PostMapping("/createUser")
    public ResponseEntity<CommonResponse> saveUser(@RequestBody UserRequest userRequest){
        return ResponseUtil.getCreatedResponse(userService.saveUser(userRequest));
    }
    @GetMapping("/getAllUsers")
    public ResponseEntity<CommonResponse> getAllUsers(){
        return ResponseUtil.getOkResponse(userService.fetchAllUsers());
    }
    @GetMapping("/getUserByEmail/{email}")
    public ResponseEntity<CommonResponse> getUserByEmail(@PathVariable String email){
        return ResponseUtil.getOkResponse(userService.getUserByEmail(email));
    }
    @DeleteMapping("/deleteUser/{email}")
    public ResponseEntity<CommonResponse> deleteUser(@PathVariable String email){
        userService.deleteUser(email);
        return ResponseUtil.getOkResponse("User Deleted Successfully");
    }
    @PatchMapping("/approveVendor/{email}")
    public ResponseEntity<CommonResponse> approveVendor(@PathVariable String email){
        userService.approveVendor(email);
        return ResponseUtil.getOkResponse("Vendor Approved Successfully");
    }
    @PutMapping("/updateUser/{email}")
     public ResponseEntity<CommonResponse> updateUser(@PathVariable String email, @RequestBody UserRequest userRequest){
        return ResponseUtil.getOkResponse(userService.updateUser(email,userRequest));
    }

    @GetMapping("/getUserById/{userId}")
    public UserResponse getUserById(@PathVariable Integer userId){
        return userService.getUserById(userId);
    }

    @GetMapping("/call-payment")
    public ResponseEntity<String> callPayment() {
        return ResponseEntity.ok(userService.callPaymentService());
    }

}
