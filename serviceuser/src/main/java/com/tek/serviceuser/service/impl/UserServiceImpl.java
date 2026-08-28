package com.tek.serviceuser.service.impl;

import com.tek.serviceuser.dto.UserRequest;
import com.tek.serviceuser.dto.UserResponse;
import com.tek.serviceuser.entity.User;
import com.tek.serviceuser.enums.Role;
import com.tek.serviceuser.enums.Status;
import com.tek.serviceuser.exception.AlreadyDoneException;
import com.tek.serviceuser.exception.DataNotFoundException;
import com.tek.serviceuser.repository.UserRepository;
import com.tek.serviceuser.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;
    @Override
    public UserResponse saveUser(UserRequest userRequest) {
        User user=new User();
        BeanUtils.copyProperties(userRequest,user);
        user.setRole(Role.USER);
        if ("vendor".equalsIgnoreCase(userRequest.getUserType())) {
            user.setRole(Role.VENDOR);
            user.setStatus(Status.INACTIVE);
            user.setModifiedByName(userRequest.getName());
            user.setCreatedByName(userRequest.getName());
        } else {
            user.setRole(Role.USER);
            user.setStatus(Status.ACTIVE);
            user.setModifiedByName(userRequest.getName());
            user.setCreatedByName(userRequest.getName());
        }

        userRepository.save(user);
        UserResponse response=new UserResponse();
        BeanUtils.copyProperties(user,response);
        return response;
    }

    @Override
    public List<UserResponse> fetchAllUsers() {
        List<User> userList = userRepository.findAll();
        List<UserResponse> responseList=new ArrayList<>();

            for(User user:userList){
                if (!Role.ADMIN.equals(user.getRole())){
                    UserResponse userResponse=new UserResponse();
                    BeanUtils.copyProperties(user,userResponse);
                    responseList.add(userResponse);
                }
            }

        return responseList;
    }

    @Override
    public UserResponse getUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new DataNotFoundException("User not Found"));
        UserResponse userResponse = new UserResponse();
        if (!Role.ADMIN.equals(user.getRole())) {
            BeanUtils.copyProperties(user, userResponse);
        }
        return userResponse;
    }

    @Override
    public void deleteUser(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new DataNotFoundException("User not Found"));
        if (!Role.ADMIN.equals(user.getRole())) {
            userRepository.delete(user);
        }
    }
    @Override
    public void approveVendor(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new DataNotFoundException("User not found"));
        if (!Role.VENDOR.equals(user.getRole())) {
            throw new DataNotFoundException("User is not a vendor");
        }
        if (Status.ACTIVE.equals(user.getStatus())) {
            throw new AlreadyDoneException("Vendor is already approved");
        }
        user.setStatus(Status.ACTIVE);
        userRepository.save(user);
    }

    @Override
    public UserResponse updateUser(String email, UserRequest userRequest) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new DataNotFoundException("User not found"));
//        if(userRequest.getUserType().equalsIgnoreCase("user")){
//            user.setRole(Role.USER);
//            user.setStatus(Status.ACTIVE);
//            user.setModifiedByName("USER");
//            user.setCreatedByName("USER");
//        }else if(userRequest.getUserType().equalsIgnoreCase("vendor")){
//            user.setRole(Role.VENDOR);
//            user.setStatus(Status.ACTIVE);
//            user.setModifiedByName("VENDOR");
//            user.setCreatedByName("VENDOR");
//        }else {
//            throw new DataNotFoundException("Invalid user type");
//        }
        BeanUtils.copyProperties(userRequest,user);
        userRepository.save(user);
        UserResponse response=new UserResponse();
        BeanUtils.copyProperties(user,response);
        return response;
    }

    @Override
    public UserResponse getUserById(Integer id) {
        User user = userRepository.findByUserId(id).orElseThrow(()->new DataNotFoundException("user not found"));
        UserResponse response=new UserResponse();
        BeanUtils.copyProperties(user,response);
        return response;
    }

    @Override
    public String callPaymentService() {
        return restTemplate.getForObject("http://localhost:8099/pay", String.class);
    }

}

