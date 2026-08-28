package com.tek.serviceuser.repository;

import com.tek.serviceuser.entity.User;
import com.tek.serviceuser.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Integer> {
    Optional<User> findByEmail(String mail);


   Optional<User>findByUserId(Integer id);
}
