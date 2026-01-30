package com.token.controller;

import com.token.JwtToken;
import com.token.payload.JwtAuthRequest;
import com.token.payload.JwtAuthResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MyController {
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtToken jwtToken;

	@PostMapping("/login")
	public ResponseEntity<JwtAuthResponse> login(@RequestBody JwtAuthRequest jwtAuthRequest) {
		
		System.out.println("*****");
       
		String username = jwtAuthRequest.getUsername();
		String password = jwtAuthRequest.getPassword();
		
		UserDetails userDetails = authenticate(username,password);
		
		//GENERATE TOKEN ON THE BASIC OF UserDetails OBJECT
		
		String myToken = jwtToken.generateMyToken(userDetails);//NEW ERA
		
		JwtAuthResponse jwtAuthResponse = new JwtAuthResponse();
		jwtAuthResponse.setToken(myToken);
		
		return new ResponseEntity<>(jwtAuthResponse,HttpStatus.OK);
		
	}

	private UserDetails authenticate(String username, String password) {
		
		UsernamePasswordAuthenticationToken userpass = new UsernamePasswordAuthenticationToken(username, password);
		Authentication authenticate = authenticationManager.authenticate(userpass);
		UserDetails userDetails  = (UserDetails) authenticate.getPrincipal();
		return userDetails;
		
	}

	@GetMapping("/member")
	public ResponseEntity<String> member() {
		
		return ResponseEntity.ok("MEMBER ACCESSED");

	}

	@GetMapping("/admin")
	public ResponseEntity<String> admin() {
		
		return ResponseEntity.ok("ADMIN ACCESSED");
		
	}
}
