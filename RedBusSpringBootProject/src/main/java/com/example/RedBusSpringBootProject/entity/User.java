package com.example.RedBusSpringBootProject.entity;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Entity
public class User {
    
    // PK
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Size(min = 3 , max = 50 , message = "username must contain 3 to 50 characters")
    private String username;

    @NotBlank
    @Size(min = 3 , message = "password must contain min 8 characters...")
    private String password;

    // @Email(message = "please enter valid email format")
    // private String Email;

    // private Long Phone;

    // mappings
    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "passenger_id")
    private Passenger passenger;

    // role of user
    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;

    // one user -> many bus
    @OneToMany(mappedBy = "user")
    @JsonIgnore
    private List<Bus> bus = new ArrayList<>();

    public User(){}

    public User(
            @NotBlank @Size(min = 3, max = 50, message = "username must contain 3 to 50 characters") String username,
            @NotBlank @Size(min = 3, message = "password must contain min 8 characters...") String password) {
        this.username = username;
        this.password = password;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public List<Bus> getBus() {
        return bus;
    }

    public void setBus(List<Bus> bus) {
        this.bus = bus;
    }

    
}
