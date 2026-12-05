package com.sp.main.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class EmployeeLoginDto {
	@NotBlank(message = "Enter email")
	@Pattern(regexp="^[A-Za-z0-9._%+-]+\\.(admin|emp)@gmail\\.com$",
	message="email format Aa0.admin@gmail.com- for admin and Aa0.emp@gmail.com-employee")
	private String emp_email;
	
	@NotBlank(message="Enter password---")
	@Pattern(regexp="^(?=.*[0-9])(?=.*[A-Z])(?=.*[@#$%^&+=]).{4,}$",
	message="Must have one UC-LC-SC-NUM,min 4 chars")
	private String emp_password;

	public String getEmp_email() {
		return emp_email;
	}

	public void setEmp_email(String emp_email) {
		this.emp_email = emp_email;
	}

	public String getEmp_password() {
		return emp_password;
	}

	public void setEmp_password(String emp_password) {
		this.emp_password = emp_password;
	}
	
	
}
