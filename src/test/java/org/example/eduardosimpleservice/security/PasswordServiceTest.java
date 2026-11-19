package org.example.eduardosimpleservice.security;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

public class PasswordServiceTest {

    private final PasswordEncoder encoder = new BCryptPasswordEncoder();

    private final PasswordService passwordService = new PasswordService(encoder);

    @Test
    void shouldHashPassword() {
        String password = "password123";

        String hashed = passwordService.hashedPassword(password);

        assertNotEquals(password, hashed);
    }

    @Test
    void shouldVerifyCorrectPassword() {
        String password = "password123";

        String hashed = passwordService.hashedPassword(password);

        assertTrue(
                passwordService.verifyPassword(password, hashed)
        );
    }

    @Test
    void shouldRejectIncorrectPassword() {
        String password = "password123";

        String hashed = passwordService.hashedPassword(password);

        assertFalse(
                passwordService.verifyPassword(
                        "incorrectPassword",
                        hashed
                )
        );
    }
}
