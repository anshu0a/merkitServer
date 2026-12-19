
package com.merkit.config;

import com.merkit.entity.Role;
import com.merkit.repo.RoleRepository;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class RunnerFile {

    private final RoleRepository roleRepository;

    public RunnerFile(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void initializeRoles() {

        createRole("ADMIN", "Administrator with full access");
        createRole("USER", "Regular user");
    }

    private void createRole(String roleName, String description) {

        if (roleRepository.findByRoleName(roleName).isEmpty()) {
            Role role = new Role();
            role.setRoleName(roleName);
            role.setDescription(description);
            roleRepository.save(role);
        }
    }
}
