package com.spring.crm.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration

public class SecurityConfig {

//    @Bean
//    public UserDetailsService userDetailsService(){
//
//        UserDetails user2 = User.builder().username("admin").password("$2a$12$gjHW7RoOC0xVm5A62y57Qe0DBjntzgt1VQ.cKKUddJnLsoSI.h3DG").build();
//        return new InMemoryUserDetailsManager(user2);
//    }

    //encoding bcrypt for the hashcode used in above code

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}

 // UserDetails user1 = User.builder().username("admin").password("{noop}admin").build();