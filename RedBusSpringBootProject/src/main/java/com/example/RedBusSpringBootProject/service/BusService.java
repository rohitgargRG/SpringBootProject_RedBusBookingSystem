package com.example.RedBusSpringBootProject.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import com.example.RedBusSpringBootProject.entity.Bus;
import com.example.RedBusSpringBootProject.entity.RoleType;
import com.example.RedBusSpringBootProject.entity.User;
import com.example.RedBusSpringBootProject.exception.ResourceNotFoundException;
import com.example.RedBusSpringBootProject.repository.BusRepository;
import com.example.RedBusSpringBootProject.repository.UserRepository;

@RestController
public class BusService {
    
    @Autowired
    private BusRepository busrepo;
    @Autowired
    private UserRepository userepo;

    // 1 . create a bus -> only ADMIN can creat a bus
    public Bus createBus(Bus bus , String username){

        // check if the user exists in DB 
        User user = userepo.findByUsername(username)
        .orElseThrow(() -> new ResourceNotFoundException("User Not Found..."));

        // check if Bus with same no already exists in DB
        Optional<Bus> checkBus = busrepo.findByNumber(bus.getNumber());

        if(checkBus.isPresent()){
            throw new RuntimeException("Bus with this Number Already Exists...");
        }

        // check if it is Admin or not
        if(user.getRole().getRoletype() != RoleType.ADMIN){
            throw new RuntimeException("Only Admin can create a Bus...");
        }

        // assign user to bus
        bus.setUser(user);

        // save the bus and return
        return busrepo.save(bus);
    }

    // 2 . get all Buses
    public List<Bus> getAllBuses(){
        return busrepo.findAll();
    }

    // 3 . get All Buses from a source to destination
    public List<Bus> getAllBuses(String source , String destination){
        return busrepo.findBySourceIgnoreCaseAndDestinationIgnoreCase(source , destination);
    }

}
