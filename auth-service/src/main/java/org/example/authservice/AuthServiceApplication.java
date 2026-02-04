package org.example.authservice;


import org.example.authservice.Repository.AppUserRepository;
import org.example.authservice.entities.AppUser;
import org.example.authservice.entities.Role;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class AuthServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(AppUserRepository userRepository,
                             PasswordEncoder passwordEncoder) {
        return args -> {

            if (!userRepository.existsByUsername("admin")) {
                userRepository.save(
                        AppUser.builder()
                                .username("admin")
                                .mail("admin@gmail.com")
                                .password(passwordEncoder.encode("1234"))
                                .role(Role.ADMIN)
                                .build()
                );
            }

            if (!userRepository.existsByUsername("user")) {
                userRepository.save(
                        AppUser.builder()
                                .username("user")
                                .mail("user@gmail.com")
                                .password(passwordEncoder.encode("1234"))
                                .role(Role.USER)
                                .build()
                );
            }


        };
    }

}
