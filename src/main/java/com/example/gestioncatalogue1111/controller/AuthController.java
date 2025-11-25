package com.example.gestioncatalogue1111.controller;

import com.example.gestioncatalogue1111.security.JwtService;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor

public class AuthController {


     private AuthenticationManager authenticationManager;
     private JwtService jwtService;
     private UserDetailsService userDetailsService;
    @PostMapping("/api/login")

    public String login(@RequestBody AuthenticationRequest authenticationRequest){

        Authentication authentication = authenticationManager.authenticate( new UsernamePasswordAuthenticationToken(
                authenticationRequest.getUsername(),authenticationRequest.getPassword()
        ));

    UserDetails userDetails = userDetailsService.loadUserByUsername(authentication.getName());

            return jwtService.generateToken(userDetails);

    }



}

@Data
class AuthenticationRequest{
    private String username ;
    private String password;
}
