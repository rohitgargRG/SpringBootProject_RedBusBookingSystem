package com.example.RedBusSpringBootProject.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.RedBusSpringBootProject.entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger , Integer> {
    
}
