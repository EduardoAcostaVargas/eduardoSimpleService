package org.example.eduardosimpleservice;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordHashGenerator {

    public static void main(String[] args) {
        PasswordEncoder encoder = new BCryptPasswordEncoder();

        String password = "SuperSecretPassword123";

        String hashedPassword = encoder.encode(password);

        System.out.println("Original password: " + password);
        System.out.println("Hashed password: " + hashedPassword);

        boolean matches = encoder.matches(
                password,
                hashedPassword
        );

        System.out.println("Password matches: " + matches);
    }

    //$2a$10$fPXhikajyR077vwiBnr/heyG5dL3qLkMZVnfiXWW.v/CkpRJlB49C
}
