//package com.spring.crm.DTO;
//
//import com.spring.crm.model.Department;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//import org.jspecify.annotations.Nullable;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.util.ArrayList;
//import java.util.Collection;
//
//
//@NoArgsConstructor
//@AllArgsConstructor
//@Getter
//@Setter
//public class UserReqDTO implements UserDetails {
//    private Long id;
//    private String username;
//    private String password;
//    private Department department;
//
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return new ArrayList<>();
//    }
//
//    @Override
//    public @Nullable String getPassword() {
//        return this.password;
//    }
//
//    @Override
//    public String getUsername() {
//        return this.username;
//    }
//}
