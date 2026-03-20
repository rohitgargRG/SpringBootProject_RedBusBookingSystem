package com.example.RedBusSpringBootProject.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;

@Entity
public class Passenger {

    // PK
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Size(min = 3 , max = 50 , message = "username must contain 3 to 50 characters")
    private String name;

    @Email(message = "please enter valid email format")
    private String email;

    private Long phone;

    private String gender;

    // one user -> one passenger
    // @OneToOne(mappedBy = "passenger")
    // private User user;


    // // one passenger -> many bookings
    // @OneToMany(mappedBy = "passenger")
    // private List<Booking> bookings = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;

    public Passenger(){}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }  
}
