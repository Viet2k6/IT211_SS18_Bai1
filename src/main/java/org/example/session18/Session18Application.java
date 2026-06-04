package org.example.session18;

import org.example.session18.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Session18Application implements CommandLineRunner {
    @Autowired
    private RoleService roleService;
    public static void main(String[] args) {
        SpringApplication.run(Session18Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        roleService.initializeRoles();
    }
}
