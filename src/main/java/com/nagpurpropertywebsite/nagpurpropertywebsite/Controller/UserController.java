package com.nagpurpropertywebsite.nagpurpropertywebsite.Controller;

import com.nagpurpropertywebsite.nagpurpropertywebsite.DTO.ChangePasswordRequest;
import com.nagpurpropertywebsite.nagpurpropertywebsite.DTO.UpdateUserDto;
import com.nagpurpropertywebsite.nagpurpropertywebsite.DTO.UserDto;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Entity.JwtRequest;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Entity.JwtResponse;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Entity.User;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Service.AuthService;
import com.nagpurpropertywebsite.nagpurpropertywebsite.Service.UserService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private AuthService authService;
    @Autowired
    private UserService userService;


    @PostConstruct
    public void initRoleAndUser() {
        userService.initRoleAndUser();
    }


    @PostMapping({"/registerUser"})
    public User registerNewAdmin(@RequestBody User user) {
        return userService.registeruser(user);
    }

    @PostMapping("/auth/login")
    public JwtResponse createJwtToken(@RequestBody JwtRequest jwtRequest) throws Exception {
        return authService.createJwtToken(jwtRequest);
    }


    @GetMapping("/Alluser")
    @PreAuthorize("hasRole('Admin')")
    public ResponseEntity<List<UserDto>> getAllUser(){
        List <UserDto> user= userService.getAlluser();
        return ResponseEntity.ok(user);

    }

    @GetMapping("/myProfile")
    public UserDto getMyProfile(Authentication authentication) {

        String email = authentication.getName();

        return userService.getMyProfile(email);
    }

    @PostMapping("/changePassword")
    public ResponseEntity<String> changePassword(
            @RequestBody ChangePasswordRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        userService.changePassword(email, request);

        return ResponseEntity.ok("Password changed successfully");
    }

    @PutMapping("/updateProfile")
    public User updateProfile(

            @RequestBody UpdateUserDto dto,

            Authentication authentication) {

        String email = authentication.getName();

        return userService.updateProfile(email, dto);
    }
}
