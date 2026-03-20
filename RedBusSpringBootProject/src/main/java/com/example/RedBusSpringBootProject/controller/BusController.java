package com.example.RedBusSpringBootProject.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.RedBusSpringBootProject.entity.Bus;
import com.example.RedBusSpringBootProject.service.BusService;

@RestController
public class BusController {
    
    @Autowired
    private BusService busServ;

    // 1 . create a Bus
    @PostMapping("/createBus")
    public Bus createBus(@RequestBody Bus bus , @RequestParam String username){
        return busServ.createBus(bus, username);
    }
    // http://localhost:8080/createBus?username=rohit

    // 2 . get All Buses
    @GetMapping("/getAllBuses")
    public List<Bus> getAllBuses(){
        return busServ.getAllBuses();
    }
    // http://localhost:8080/getAllBuses

    // 3 . get All Buses from a source to destination
    @GetMapping("/searchBus")
    public List<Bus> searchBus(@RequestParam String source , @RequestParam String destination){
        return busServ.getAllBuses(source,destination);
    }
    // http://localhost:8080/searchBus?source=Nagpur&destination=Pune

}
