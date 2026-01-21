package com.spring.crm.service.Implementation;


import com.spring.crm.model.User;
import com.spring.crm.repository.UserRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;



@Service
public class CustomUserDetailServices implements UserDetailsService {
    @Autowired
    private  UserRepository userRepository;

    @Autowired
    private PasswordEncoder encoder;

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        System.out.println(username);
        return userRepository.findByUsername(username).
                orElseThrow(()-> new UsernameNotFoundException("user not found"));
    }


    public String registerUser(User user){

        user.setUsername(user.getUsername());
        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User Registered Successfully";

    }




}

