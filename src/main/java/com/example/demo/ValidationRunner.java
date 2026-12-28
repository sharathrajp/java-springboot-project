package com.example.demo;

import com.example.demo.entity.AppUser;
import com.example.demo.repository.AppUserRepository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class ValidationRunner implements CommandLineRunner {

    private final AppUserRepository appUserRepository;
    private final Validator validator;

    public ValidationRunner(AppUserRepository appUserRepository, Validator validator) {
        this.appUserRepository = appUserRepository;
        this.validator = validator;
    }

    @Override
    public void run(String... args) {
        AppUser invalidUser = new AppUser("", "not-an-email", -5);

        Set<ConstraintViolation<AppUser>> violations = validator.validate(invalidUser);

        if (!violations.isEmpty()) {
            System.out.println("Validation errors:");
            violations.forEach(v ->
                    System.out.println(v.getPropertyPath() + ": " + v.getMessage())
            );
            return;
        }

        appUserRepository.save(invalidUser);
    }
}
