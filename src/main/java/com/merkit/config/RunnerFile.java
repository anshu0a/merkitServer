
package com.merkit.config;

import com.merkit.entity.Role;
import com.merkit.repo.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class RunnerFile implements CommandLineRunner {

    private final RoleRepository roleRepository;

    public RunnerFile(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) {
        if (roleRepository.findByRoleName("ADMIN").isEmpty()) {
            Role admin = new Role();
            admin.setRoleName("ADMIN");
            roleRepository.save(admin);
        }

        if (roleRepository.findByRoleName("USER").isEmpty()) {
            Role user = new Role();
            user.setRoleName("USER");
            roleRepository.save(user);
        }
    }
}
