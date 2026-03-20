package com.example.RedBusSpringBootProject.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.RedBusSpringBootProject.entity.Booking;
import com.example.RedBusSpringBootProject.entity.BookingRequest;
import com.example.RedBusSpringBootProject.entity.Bus;
import com.example.RedBusSpringBootProject.entity.Passenger;
import com.example.RedBusSpringBootProject.entity.User;
import com.example.RedBusSpringBootProject.exception.ResourceNotFoundException;
import com.example.RedBusSpringBootProject.repository.BookingRepository;
import com.example.RedBusSpringBootProject.repository.BusRepository;
import com.example.RedBusSpringBootProject.repository.PassengerRepository;
import com.example.RedBusSpringBootProject.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class BookingService {

    @Autowired
    private UserRepository userepo;
    @Autowired
    private BusRepository busrepo;
    @Autowired
    private BookingRepository bookrepo;
    @Autowired
    private PassengerRepository passengerrepo;

    
    // book seats
    public Booking bookSeats(BookingRequest bookingDetails){

        // 1 . check if user Exists / get user
        User user = userepo.findByUsername(bookingDetails.getUsername())
        .orElseThrow(() -> new ResourceNotFoundException("User Not Found..."));

        // 2 . get Bus / check if Bus exists
        Bus bus = busrepo.findById(bookingDetails.getBusId())
        .orElseThrow(() -> new ResourceNotFoundException("Bus Not Found..."));

        // 3 . no of seats to book
        int seats = bookingDetails.getPassengers().size();

        // 4 . validate seats
        if(seats <= 0){
            throw new RuntimeException("Invalid passengers...");
        }

        // 5 . check if seats are available on bus or not
        if(bus.getAvailable_Seats() < seats){
            throw new RuntimeException("Not Enough Seats Available in this Bus , please try booking another Bus...");
        }

        // 6 . create a Booking -> row for this will be created in table
        Booking newBooking = new Booking();
        newBooking.setUser(user);
        newBooking.setBus(bus);
        newBooking.setSeatsBooked(seats);
        newBooking.setTotalFare(seats * bus.getFare());
        

        // 7 . link passengers
        List<Passenger> passengers = bookingDetails.getPassengers();

        // for all the passenger in this booking , mark the booking
        for(Passenger p : passengers){
            p.setBooking(newBooking);
        }

        // 8 . for the new Booking , set Passengers list
        newBooking.setPassengers(passengers);
        // newBooking.setStatus(BookingStatus.BOOKED);

        // 9 . update seats available in the Bus after Booking
        bus.setAvailable_Seats(bus.getAvailable_Seats()-seats);

        // 10 . save this Booking
        return bookrepo.save(newBooking);
    }

    // cancel booking
    @Transactional
    public String cancelBooking(Integer passenger_id , Integer booking_id){

        // 1 . check if booking_id exists -> get booking
        Booking booking = bookrepo.findById(booking_id)
        .orElseThrow(() -> new RuntimeException("Booking Not Found..."));

        // 2 . check if passenger exists
        List<Passenger> passengers = booking.getPassengers();

        Passenger cancelPassenger = null;
        for(Passenger p : passengers){
            if(p.getId() == passenger_id){
                cancelPassenger = p;
                break;
            }
        }

        if(cancelPassenger == null) throw new ResourceNotFoundException("Passenger does not exists...");
        
        // update status
        // booking.setStatus(BookingStatus.CANCELLED);

        // 3 . remove that passenger
        booking.getPassengers().remove(cancelPassenger);

        // add one more seat
        booking.getBus().setAvailable_Seats(booking.getBus().getAvailable_Seats()+1);

        // save the updated booking
        bookrepo.save(booking);

        return "Booking Cancelled Suiccefully...";
    } 

    // booking history
    public List<Booking> bookingHistoryOfUser(String username){

        // 1 . find user of that username
        User user = userepo.findByUsername(username)
        .orElseThrow(() -> new ResourceNotFoundException("User Not Found..."));

        // 2. Fetch bookings
        List<Booking> bookings = bookrepo.findByUser(user);

        return bookings;
    }
}
