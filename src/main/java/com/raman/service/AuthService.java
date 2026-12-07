package com.raman.service;

import com.raman.dto.ForgotPasswordResponseDTO;
import com.raman.dto.ForgotPasswordTokenDTO;
import com.raman.dto.LoginRequestDTO;
import com.raman.dto.LoginResponseDTO;
import com.raman.dto.ResetPasswordDTORequest;

public interface AuthService {
	
	
	public LoginResponseDTO login(LoginRequestDTO loginRequest);
	public ForgotPasswordResponseDTO forgotPassword(String email);
	
	public String resetPassword(ResetPasswordDTORequest request);

}
