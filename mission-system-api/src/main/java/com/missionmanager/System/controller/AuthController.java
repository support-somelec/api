package com.missionmanager.System.controller;


import java.util.Optional;

import javax.validation.Valid;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.missionmanager.System.dto.AuthResponse;
import com.missionmanager.System.dto.LoginRequest;
import com.missionmanager.System.dto.SignUpRequest;
import com.missionmanager.System.entity.User;
import com.missionmanager.System.exception.DuplicatedUserInfoException;
import com.missionmanager.System.security.TokenProvider;
import com.missionmanager.System.security.WebSecurityConfig;
import com.missionmanager.System.services.UserService;

import io.swagger.v3.oas.annotations.Hidden;

@CrossOrigin(origins="*")
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final TokenProvider tokenProvider;

    public AuthController(UserService userService, PasswordEncoder passwordEncoder,
			AuthenticationManager authenticationManager, TokenProvider tokenProvider) {
		super();
		this.userService = userService;
		this.passwordEncoder = passwordEncoder;
		this.authenticationManager = authenticationManager;
		this.tokenProvider = tokenProvider;
	}
    @Hidden
	@PostMapping("/authenticate")
    public ResponseEntity<AuthResponse>  login(@Valid @RequestBody LoginRequest loginRequest) {
		final HttpHeaders httpHeaders= new HttpHeaders();
	    httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		String token = authenticateAndGetToken(loginRequest.getUsername(), loginRequest.getPassword());
       System.out.print("Token : "+token);
       return new ResponseEntity<AuthResponse>(new AuthResponse(token), httpHeaders, HttpStatus.OK);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/signup")
    public AuthResponse signUp(@Valid @RequestBody SignUpRequest signUpRequest) {
        if (userService.hasUserWithUsername(signUpRequest.getUsername())) {
            throw new DuplicatedUserInfoException(String.format("Username %s already been used", signUpRequest.getUsername()));
        }
        if (userService.hasUserWithEmail(signUpRequest.getEmail())) {
            throw new DuplicatedUserInfoException(String.format("Email %s already been used", signUpRequest.getEmail()));
        }

        userService.saveUser(mapSignUpRequestToUser(signUpRequest));

        String token = authenticateAndGetToken(signUpRequest.getUsername(), signUpRequest.getPassword());
        return new AuthResponse(token);
    }

    private String authenticateAndGetToken(String username, String password) {
    	System.out.println(username+"/"+password);
    	Authentication authentication=null;
    	try {
    		  authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
		} catch (Exception e) {
			System.out.println(e);
		}
       
        System.out.println(" authentication.isAuthenticated(): "+ authentication.isAuthenticated());
        return tokenProvider.generate(authentication);
    }
    
    @PostMapping("/updatepassword")
    public ResponseEntity<User>  login(@RequestParam String username , @RequestParam  String password) {
    	 Optional<User> user = userService.getUserByUsername(username);
    	 User userUpdated = user.get();
    	 userUpdated.setPassword(passwordEncoder.encode(password));
    	 
    	 userService.saveUser(userUpdated);
    	
       return new ResponseEntity<User>(userUpdated, HttpStatus.OK);
    }


    private User mapSignUpRequestToUser(SignUpRequest signUpRequest) {
        User user = new User();
        user.setUsername(signUpRequest.getUsername());
        user.setPassword(passwordEncoder.encode(signUpRequest.getPassword()));
        user.setName(signUpRequest.getName());
        user.setEmail(signUpRequest.getEmail());
        user.setRole(WebSecurityConfig.USER);
        return user;
    }
}
