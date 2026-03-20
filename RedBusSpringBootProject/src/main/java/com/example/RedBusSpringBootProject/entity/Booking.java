package com.example.RedBusSpringBootProject.entity;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
public class Booking {
    
    // PK
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @Min(1)
    private Integer seatsBooked;

    private Integer totalFare;

    // user who booked
    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    // which bus booked
    @ManyToOne
    @JoinColumn(name = "bus_id")
    private Bus bus;

    //  passengers
    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL , orphanRemoval = true)
    @JsonIgnore
    private List<Passenger> passengers;

    // @Enumerated(EnumType.STRING)
    // private BookingStatus status;


    public Booking(){}

    public Booking(@NotNull @Min(1) Integer seatsBooked, Bus bus, User user) {
        this.seatsBooked = seatsBooked;
        this.bus = bus;
        this.user = user;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getSeatsBooked() {
        return seatsBooked;
    }

    public void setSeatsBooked(Integer seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    public Bus getBus() {
        return bus;
    }

    public void setBus(Bus bus) {
        this.bus = bus;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Integer getTotalFare() {
        return totalFare;
    }

    public void setTotalFare(Integer totalFare) {
        this.totalFare = totalFare;
    }

    public List<Passenger> getPassengers() {
        return passengers;
    }

    public void setPassengers(List<Passenger> passengers) {
        this.passengers = passengers;
    }

    // public BookingStatus getStatus() {
    //     return status;
    // }

    // public void setStatus(BookingStatus status) {
    //     this.status = status;
    // }    
}
