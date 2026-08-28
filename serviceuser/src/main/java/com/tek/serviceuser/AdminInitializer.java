package com.tek.serviceuser;



import com.tek.serviceuser.entity.User;
import com.tek.serviceuser.enums.Role;
import com.tek.serviceuser.enums.Status;
import com.tek.serviceuser.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if(userRepository.findByEmail("admin@admin.com").isEmpty()){

            User admin = new User();

            admin.setName("Super Admin");
            admin.setEmail("admin@admin.com");

            admin.setPassword("admin123");

            admin.setRole(Role.ADMIN);
            admin.setStatus(Status.ACTIVE);
            admin.setUsername("admin");
            admin.setPhone("1234567890");
            admin.setUserId(9002);
            admin.setCreatedByName("ADMIN");
            admin.setModifiedByName("ADMIN");

            userRepository.save(admin);

        }
    }
}
