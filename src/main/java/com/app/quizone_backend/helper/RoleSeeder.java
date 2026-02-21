package com.app.quizone_backend.helper;

import com.app.quizone_backend.entity.Roles;
import com.app.quizone_backend.enums.RoleType;
import com.app.quizone_backend.repository.RolesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class RoleSeeder implements CommandLineRunner {
    @Autowired
    private RolesRepository rolesRepositorye;

    @Override
    public void run(String... args) throws Exception {
        for (RoleType roleType : RoleType.values()) {
            String roleName = roleType.name();
            rolesRepositorye.findByRoleName(roleName)
                    .orElseGet(() -> rolesRepositorye.save(
                            new Roles(roleName)
                    ));
        }
    }
}
