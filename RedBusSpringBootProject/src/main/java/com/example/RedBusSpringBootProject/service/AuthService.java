package com.example.RedBusSpringBootProject.service;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.RedBusSpringBootProject.entity.Role;
import com.example.RedBusSpringBootProject.entity.User;
import com.example.RedBusSpringBootProject.exception.ResourceNotFoundException;
import com.example.RedBusSpringBootProject.exception.UserAlreadyExistsException;
import com.example.RedBusSpringBootProject.repository.RoleRepository;
import com.example.RedBusSpringBootProject.repository.UserRepository;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userrepo;
    @Autowired
    private RoleRepository rolerepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    // 1 . register
    public String registerUser(User newUser){

        // System.out.println("Incoming User: " + newUser);

        // first check if user already exists
        Optional<User> user = userrepo.findByUsername(newUser.getUsername());

        if(user.isPresent()){
            throw new UserAlreadyExistsException("User Already Exists...");
        }

        // System.out.println("Role: " + newUser.getRole());

        if(newUser.getRole() == null || newUser.getRole().getRoletype() == null){
            throw new RuntimeException("Role is missing or invalid");
        }

        // check whether role is assigned or not
        Optional<Role> userrole = rolerepo.findByRoletype(newUser.getRole().getRoletype());

        if(userrole.isEmpty()){
            throw new ResourceNotFoundException("Role Not Found...");
        }

        // assign the role to new User
        newUser.setRole(userrole.get());
        newUser.setPassword(passwordEncoder.encode(newUser.getPassword())); 

        // now save the user
        userrepo.save(newUser);

        return "User Registered Successfully...";
    }


    // 2 . login
    public String login(User existingUser){

        // System.out.println("Incoming User: " + newUser);

        // first check if user already exists or not
        Optional<User> user = userrepo.findByUsername(existingUser.getUsername());

        if(user.isEmpty()){
            throw new ResourceNotFoundException("User does not Exists...");
        }

        // System.out.println("Role: " + newUser.getRole());

        if(existingUser.getRole() == null || existingUser.getRole().getRoletype() == null){
            throw new RuntimeException("Role is missing or invalid");
        }

        // check whether role is assigned or not
        Optional<Role> userrole = rolerepo.findByRoletype(existingUser.getRole().getRoletype());

        if(userrole.isEmpty()){
            throw new ResourceNotFoundException("Role Not Found...");
        }

        // check credentials
        if(existingUser.getUsername().equals(user.get().getUsername()) && existingUser.getPassword().equals(user.get().getPassword())){
            return "login Successfull as " + existingUser.getRole().getRoletype() + " ...";
        }

        return "login failed...";
    }
    




}
