package com.tek.productservice.feignclient;

import com.tek.productservice.commons.CommonResponse;
import com.tek.productservice.dto.user.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient("SERVICEUSER")
public interface UserFeignClient {
    @GetMapping("/api/v1/users/getUserById/{userId}")
    UserResponse getUserById(@PathVariable("userId") Integer userId);
}
