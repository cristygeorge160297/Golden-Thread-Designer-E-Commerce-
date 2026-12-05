package com.sp.main.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CustomerLoginDto {
	@NotBlank(message="Enter phone number---")
	@Pattern(regexp="^[6-9]\\d{9}$",
	message="phone no -10 digits, starts with 9/8/7/6") 
	private String cus_phone;
	
	@NotBlank(message="Enter password---")
	@Pattern(regexp="^(?=.*[0-9])(?=.*[A-Z])(?=.*[@#$%^&+=]).{4,}$",
	message="Must have one UC-LC-SC-NUM,min 4 chars")
	private String cus_password;

	public String getCus_phone() {
		return cus_phone;
	}

	public void setCus_phone(String cus_phone) {
		this.cus_phone = cus_phone;
	}

	public String getCus_password() {
		return cus_password;
	}

	public void setCus_password(String cus_password) {
		this.cus_password = cus_password;
	}
	
	
}
