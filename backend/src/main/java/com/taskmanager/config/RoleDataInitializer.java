package com.taskmanager.config;

import com.taskmanager.entity.Role;
import com.taskmanager.repository.RoleRepository;
import com.taskmanager.security.RoleNames;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class RoleDataInitializer implements ApplicationRunner {

    private final RoleRepository roleRepository;

    public RoleDataInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(ApplicationArguments args) {

        createRoleIfMissing(RoleNames.ROLE_USER);
        createRoleIfMissing(RoleNames.ROLE_ADMIN);
    }

    private void createRoleIfMissing(String roleName) {

        if (!roleRepository.findByName(roleName).isPresent()) {
            roleRepository.save(new Role(roleName));
        }
    }
}
