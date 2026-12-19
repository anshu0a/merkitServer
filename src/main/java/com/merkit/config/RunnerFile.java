
package com.merkit.config;

import java.time.LocalDateTime;
import java.util.List;

import com.merkit.entity.Role;
import com.merkit.entity.User;
import com.merkit.entity.UserRole;
import com.merkit.repository.RoleRepository;
import com.merkit.repository.UserRepository;
import com.merkit.repository.UserRoleRepository;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class RunnerFile {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;

    public RunnerFile(
            RoleRepository roleRepository,
            UserRepository userRepository,
            UserRoleRepository userRoleRepository) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
    }

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void initializeDatabase() {

        Role admin = createRole("ADMIN", "Administrator role");
        Role user = createRole("USER", "Default user role");
        createRole("VENDOR", "Vendor role");

        List<User> users = userRepository.findAll();

        for (User existingUser : users) {

            if (userRoleRepository
                    .findByUserAndRole(existingUser, user)
                    .isEmpty()) {

                UserRole userRole = UserRole.builder()
                        .user(existingUser)
                        .role(user)
                        .assignedAt(LocalDateTime.now())
                        .build();

                userRoleRepository.save(userRole);
            }
        }
    }

    private Role createRole(String roleName, String description) {

        return roleRepository.findByRoleName(roleName)
                .orElseGet(() -> roleRepository.save(
                        Role.builder()
                                .roleName(roleName)
                                .description(description)
                                .build()
                ));
    }
}
