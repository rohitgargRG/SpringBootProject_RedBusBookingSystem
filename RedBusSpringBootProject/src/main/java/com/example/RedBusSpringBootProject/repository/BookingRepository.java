package com.example.RedBusSpringBootProject.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.RedBusSpringBootProject.entity.Booking;
import com.example.RedBusSpringBootProject.entity.User;

public interface BookingRepository extends JpaRepository<Booking , Integer> {
    public List<Booking> findByUser(User user);
}
