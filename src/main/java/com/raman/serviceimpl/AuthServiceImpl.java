package com.raman.serviceimpl;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.raman.dto.ForgotPasswordResponseDTO;
import com.raman.dto.LoginRequestDTO;
import com.raman.dto.LoginResponseDTO;
import com.raman.dto.ResetPasswordDTORequest;
import com.raman.model.auth.User;
import com.raman.repository.UserRepository;
import com.raman.security.JwtService;
import com.raman.service.AuthService;
import com.raman.service.EmailService;

import io.jsonwebtoken.Claims;

@Service
public class AuthServiceImpl implements AuthService {

	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	private final EmailService emailService;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	
	public AuthServiceImpl(AuthenticationManager authenticationManager, JwtService jwtService,
			               EmailService emailService,UserRepository userRepository, PasswordEncoder passwordEncoder) {

		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
		this.emailService = emailService;
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public LoginResponseDTO login(LoginRequestDTO loginRequest) {

		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

		CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

		String token = jwtService.generateToken(userDetails);
		LoginResponseDTO loginResponseDTO = new LoginResponseDTO();
		loginResponseDTO.setJwtToken("Bearer " + token);

		return loginResponseDTO;
	}
	
	
	// forgotpassword : email(body)
	//response : msg consists of email 
	
	@Override
	public ForgotPasswordResponseDTO forgotPassword(String email) {
		
		Optional<User> optionalUser = userRepository.findByEmail(email);

		if(optionalUser.isPresent()) {
			String token = jwtService.generatForgotPasswordResetToken(email);
			emailService.sendForgotPasswordMail(email, token);
		}
		
		ForgotPasswordResponseDTO response = new ForgotPasswordResponseDTO();
		response.setMsg("forgot password mail is sent to the mail");
		response.setTimeStamp(LocalDateTime.now());
		return response;
	}

	@Override
	public String resetPassword(ResetPasswordDTORequest request) {

        Claims claim = jwtService.extractClaims(request.getToken());
       if(!"PASSWORD_RESET".equals(claim.get("type"))) {
    	   throw new RuntimeException("Invalid token type");
       }
       
       String email = claim.getSubject();
       User user = userRepository.findByEmail(email).get();
       
       user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
	   userRepository.save(user);
	   
		return "new password changed succesfully";
	}

}
