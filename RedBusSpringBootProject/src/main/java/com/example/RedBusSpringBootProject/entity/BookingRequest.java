package com.example.RedBusSpringBootProject.entity;
import java.util.List;

public class BookingRequest {
    
    private Integer busId;
    private String username;
    private List<Passenger> passengers;

    public BookingRequest(){}

    public BookingRequest(String username, List<Passenger> passengers) {
        this.username = username;
        this.passengers = passengers;
    }

    public Integer getBusId() {
        return busId;
    }

    public void setBusId(Integer busId) {
        this.busId = busId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<Passenger> getPassengers() {
        return passengers;
    }

    public void setPassengers(List<Passenger> passengers) {
        this.passengers = passengers;
    }  
}
