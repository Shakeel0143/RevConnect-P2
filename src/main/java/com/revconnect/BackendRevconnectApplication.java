package com.revconnect;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.revconnect")
@EntityScan(basePackages = "com.revconnect")
@ComponentScan(basePackages = "com.revconnect")
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class BackendRevconnectApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendRevconnectApplication.class, args);
    }
}
