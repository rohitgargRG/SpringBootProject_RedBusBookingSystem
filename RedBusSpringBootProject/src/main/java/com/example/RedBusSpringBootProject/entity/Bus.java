package com.example.RedBusSpringBootProject.entity;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Bus {

    // PK
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private String name;

    @NotBlank(message = "please provide Bus Number")
    @Column(unique = true)
    private String number;

    private String source;
    private String destination;

    @NotNull(message = "please enter valid seat count...")
    @Min(0)
    @Max(200)
    private Integer total_Seats;

    @Min(0)
    @Max(200)
    private Integer available_Seats;

    @NotNull(message = "please enter a valid fare...")
    private Integer fare;

    // one passenger -> many Bus
    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    // many Bus -> one user
    @OneToMany(mappedBy = "bus")
    @JsonIgnore
    private List<Booking> bookings = new ArrayList<>();

    public Bus(){}


    public Bus(String name, @NotBlank(message = "please provide Bus Number") String number, String source,
            String destination,
            @NotNull(message = "please enter valid seat count...") @Min(0) @Max(200) Integer total_Seats,
            @Min(0) @Max(200) Integer available_Seats, @NotNull(message = "please enter a valid fare...") Integer fare,
            User user) {
        this.name = name;
        this.number = number;
        this.source = source;
        this.destination = destination;
        this.total_Seats = total_Seats;
        this.available_Seats = available_Seats;
        this.fare = fare;
        this.user = user;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public Integer getAvailable_Seats() {
        return available_Seats;
    }

    public void setAvailable_Seats(Integer available_Seats) {
        this.available_Seats = available_Seats;
    }


    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Integer getTotal_Seats() {
        return total_Seats;
    }

    public void setTotal_Seats(Integer total_Seats) {
        this.total_Seats = total_Seats;
    }

    public Integer getFare() {
        return fare;
    }

    public void setFare(Integer fare) {
        this.fare = fare;
    }  
  
}
