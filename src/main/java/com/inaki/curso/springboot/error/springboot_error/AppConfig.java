package com.inaki.curso.springboot.error.springboot_error;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.inaki.curso.springboot.error.springboot_error.models.domain.User;

@Configuration
public class AppConfig {
    @Bean("default")
    List<User> usersList() {
        return Arrays.asList(
            new User(1L, "Iñaki", "García"),
            new User(2L, "Pepe", "Gonzales"),
            new User(3L, "Andrés", "Mena")
        );
    }
}
