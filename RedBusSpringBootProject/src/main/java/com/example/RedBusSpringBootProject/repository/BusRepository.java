package com.example.RedBusSpringBootProject.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.RedBusSpringBootProject.entity.Bus;

public interface BusRepository extends JpaRepository<Bus , Integer> {
    public List<Bus> findBySourceIgnoreCaseAndDestinationIgnoreCase(String source, String destination);
    public Optional<Bus> findByNumber(String number);
}
