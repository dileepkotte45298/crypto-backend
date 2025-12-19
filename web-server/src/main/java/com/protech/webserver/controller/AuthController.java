package com.protech.webserver.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.protech.datamodel.dto.Login;
import com.protech.datamodel.user.User;
import com.protech.webserver.repository.UserRespository;
import com.protech.webserver.security.JwtTokenGenerator;
import com.protech.webserver.security.manager.CustomAuthenticationManager;
import com.protech.webserver.security.provider.CustomUserDetailsService;

import java.util.Optional;

@RestController
@RequestMapping("/ui-api/auth")
public class AuthController {

    @Autowired BCryptPasswordEncoder encoder;
    @Autowired CustomAuthenticationManager customAuthenticationManager;
    @Autowired CustomUserDetailsService customUserDetailsService;
    @Autowired JwtTokenGenerator jwtTokenGenerator;
    @Autowired UserRespository userRespository;

    @PostMapping("/signup")
    public ResponseEntity<String> createUser(@RequestBody User user) {
        Optional<User> userexists = userRespository.findById(user.getUsername());
        if (userexists.isPresent()) {
            return ResponseEntity.badRequest().body("User With this username already exists! ");
        }
        String encodedUserpassword = encoder.encode(user.getPassword());
        user.setPassword(encodedUserpassword);
        userRespository.save(user);
        return ResponseEntity.ok("User Created Successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody Login loginDTO) {
        String username = loginDTO.getUsername();
        String password = loginDTO.getPassword();
        Authentication authentication = new UsernamePasswordAuthenticationToken(username, password);
        Authentication auth = customAuthenticationManager.authenticate(authentication);
        if (auth.isAuthenticated()) {
            final UserDetails userDetails = customUserDetailsService.loadUserByUsername(loginDTO.getUsername());
            final String token = jwtTokenGenerator.generateToken(userDetails);
            return ResponseEntity.ok(token);
        }
        return ResponseEntity.badRequest().body("Invalid username or password ! Plese check ");
    }
}
