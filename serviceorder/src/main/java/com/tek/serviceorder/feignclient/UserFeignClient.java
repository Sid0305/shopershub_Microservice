package com.tek.serviceorder.feignclient;

import com.tek.serviceorder.dto.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("SERVICEUSER")
public interface UserFeignClient {
    @GetMapping("/api/v1/users/getUserById/{userId}")
    UserResponse getUserById(@PathVariable("userId") Integer userId);
}
