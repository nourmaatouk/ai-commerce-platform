package org.example.authservice.Repository;


import org.example.authservice.entities.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Integer> {
    AppUser findByUsername(String username);
    boolean existsByUsername(String username);
}
