package com.example.RedBusSpringBootProject.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.example.RedBusSpringBootProject.entity.User;
import com.example.RedBusSpringBootProject.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    //Notes
    /*
    * Spring Security internally does:
    1. Takes username from login form
    2. Calls loadUserByUsername(username)
    3. Gets user from DB
    4. Compares password using PasswordEncoder
    *
    * username not found or password wrong exceptions are handled by Spring Security itself
    * */


    @Override
    public UserDetails loadUserByUsername(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword()) // must be encoded
                .roles(user.getRole().getRoletype().name())
                .build();
    }
}
