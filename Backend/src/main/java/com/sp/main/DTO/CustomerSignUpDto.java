package com.sp.main.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class CustomerSignUpDto {
	
	private int cus_id;
	
	@NotBlank(message="Enter name---")
	@Pattern(regexp="^[A-Za-z ]{2,50}$",
	message="Name should contain only letters and spaces")
	private String cus_name;
	
	@NotBlank(message = "Enter email")
	@Pattern(regexp="^[A-Za-z0-9._%+-]+@gmail\\.com$",
	message="email format Aa0.cust@gmail.com")
	private String cus_email;
	
	@NotBlank(message="Enter phone number---")
	@Pattern(regexp="^[6-9]\\d{9}$",
	message="phone no -10 digits, starts with 9/8/7/6") 
	private String cus_phone;
	
	@NotBlank(message="Enter password---")
	@Pattern(regexp="^(?=.*[0-9])(?=.*[A-Z])(?=.*[@#$%^&+=]).{4,}$",
	message="Must have one UC-LC-SC-NUM,min 4 chars")
	private String cus_password;
	
	private String cus_role;
	
	private String cus_status;
	
	

	public String getCus_status() {
		return cus_status;
	}

	public void setCus_status(String cus_status) {
		this.cus_status = cus_status;
	}

	public int getCus_id() {
		return cus_id;
	}

	public void setCus_id(int cus_id) {
		this.cus_id = cus_id;
	}

	public String getCus_name() {
		return cus_name;
	}

	public void setCus_name(String cus_name) {
		this.cus_name = cus_name;
	}

	public String getCus_email() {
		return cus_email;
	}

	public void setCus_email(String cus_email) {
		this.cus_email = cus_email;
	}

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

	public String getCus_role() {
		return cus_role;
	}

	public void setCus_role(String cus_role) {
		this.cus_role = cus_role;
	}
	
	

}
