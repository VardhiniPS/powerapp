package com.power.powerreading.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.power.powerreading.dto.ApiResponse;
import com.power.powerreading.dto.LoginRequest;
import com.power.powerreading.dto.RegisterRequest;
import com.power.powerreading.service.UserService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {


    private final UserService userService;


    private static final Logger log =
            LoggerFactory.getLogger(AuthController.class);



    public AuthController(UserService userService) {
        this.userService = userService;
    }




    /*
     * Register New User
     *
     * URL: POST /api/auth/register
     *
     */

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerUser(
            @Valid @RequestBody RegisterRequest request) {


        log.info(
                "Registration API called for email: {}",
                request.getEmail()
        );


        ApiResponse response =
                userService.registerUser(request);



        if(response.isSuccess()) {


            log.info(
                    "Registration successful for email: {}",
                    request.getEmail()
            );


            return new ResponseEntity<>(
                    response,
                    HttpStatus.CREATED
            );

        }


        log.warn(
                "Registration failed for email: {}",
                request.getEmail()
        );


        return new ResponseEntity<>(
                response,
                HttpStatus.BAD_REQUEST
        );

    }





    /*
     * Login User
     *
     * URL: POST /api/auth/login
     *
     */

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> loginUser(
            @Valid @RequestBody LoginRequest request) {


        log.info(
                "Login API called for email: {}",
                request.getEmail()
        );



        ApiResponse response =
                userService.loginUser(request);



        if(response.isSuccess()) {


            log.info(
                    "Login successful for email: {}",
                    request.getEmail()
            );


            return ResponseEntity.ok(response);

        }



        log.warn(
                "Login failed for email: {}",
                request.getEmail()
        );


        return new ResponseEntity<>(
                response,
                HttpStatus.UNAUTHORIZED
        );

    }

}