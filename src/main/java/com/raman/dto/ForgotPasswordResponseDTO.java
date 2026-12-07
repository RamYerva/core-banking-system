package com.raman.dto;

import java.time.LocalDateTime;

public class ForgotPasswordResponseDTO {
	
	private String msg;
	private LocalDateTime timeStamp;
	
	
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}
	public void setTimeStamp(LocalDateTime timeStamp) {
		this.timeStamp = timeStamp;
	}
	
	

}
