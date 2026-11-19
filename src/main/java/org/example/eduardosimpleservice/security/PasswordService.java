package org.example.eduardosimpleservice.security;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PasswordService {

    private final PasswordEncoder passwordEncoder;

    public PasswordService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public String hashedPassword(String password) {
        return passwordEncoder.encode(password);
    }

    public boolean verifyPassword(
            String password,
            String hashedPassword
    ){
        return passwordEncoder.matches(
                password, hashedPassword
        );
    }
}
