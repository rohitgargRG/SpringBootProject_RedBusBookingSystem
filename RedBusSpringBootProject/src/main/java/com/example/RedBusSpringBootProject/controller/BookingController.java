package com.example.RedBusSpringBootProject.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.RedBusSpringBootProject.entity.Booking;
import com.example.RedBusSpringBootProject.entity.BookingRequest;
import com.example.RedBusSpringBootProject.service.BookingService;


@RestController
public class BookingController {

    @Autowired
    private BookingService bookingService;
    
    // Booking method
    @PostMapping("/bookSeats")
    public Booking bookSeats(@RequestBody BookingRequest bookingDetails){
        return bookingService.bookSeats(bookingDetails);
    }
    // http://localhost:8080/bookSeats

    // view Booking History

    // cancel Booking
    @PutMapping("/cancelBooking/{passenger_id}/{booking_id}")
    public String cancelBooking(@PathVariable Integer passenger_id , @PathVariable Integer booking_id){
        return bookingService.cancelBooking(passenger_id, booking_id);
    }

    // http://localhost:8080/cancelBooking/1/1

    @GetMapping("/viewHistory/{username}")
    public List<Booking> viewUserHistory(@PathVariable String username){
        return bookingService.bookingHistoryOfUser(username);
    }

    // http://localhost:8080/viewHistory/rohit
}
