package com.example.RedBusSpringBootProject.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.RedBusSpringBootProject.entity.Role;
import com.example.RedBusSpringBootProject.entity.RoleType;

public interface RoleRepository extends JpaRepository<Role,Integer> {
    public Optional<Role> findByRoletype(RoleType role);
}
