package com.example.RedBusSpringBootProject.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.RedBusSpringBootProject.entity.User;

public interface UserRepository extends JpaRepository<User , Integer> {
    public Optional<User> findByUsername(String username);
}
