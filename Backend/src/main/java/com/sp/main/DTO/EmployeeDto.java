package com.sp.main.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class EmployeeDto {
	private Integer emp_id;

    @NotBlank(message = "Enter employee name")
    private String emp_name;

    @NotBlank(message = "Enter email")
	@Pattern(regexp="^[A-Za-z0-9._%+-]+\\.(admin|emp)@gmail\\.com$",
	message="email format Aa0.admin@gmail.com- for admin and Aa0.emp@gmail.com-employee")
	private String emp_email;

    @NotBlank(message = "Enter phone number")
    @Pattern(regexp = "^[0-9]{10}$",
            message = "Phone number must be 10 digits")
    private String emp_phone;

    @NotBlank(message="Enter password---")
	@Pattern(regexp="^(?=.*[0-9])(?=.*[A-Z])(?=.*[@#$%^&+=]).{4,}$",
	message="Must have one UC-LC-SC-NUM,min 4 chars")
	private String emp_password;

    private String emp_role;

    private String emp_status;

	public Integer getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(Integer emp_id) {
		this.emp_id = emp_id;
	}

	public String getEmp_name() {
		return emp_name;
	}

	public void setEmp_name(String emp_name) {
		this.emp_name = emp_name;
	}

	public String getEmp_email() {
		return emp_email;
	}

	public void setEmp_email(String emp_email) {
		this.emp_email = emp_email;
	}

	public String getEmp_phone() {
		return emp_phone;
	}

	public void setEmp_phone(String emp_phone) {
		this.emp_phone = emp_phone;
	}

	public String getEmp_password() {
		return emp_password;
	}

	public void setEmp_password(String emp_password) {
		this.emp_password = emp_password;
	}

	public String getEmp_role() {
		return emp_role;
	}

	public void setEmp_role(String emp_role) {
		this.emp_role = emp_role;
	}

	public String getEmp_status() {
		return emp_status;
	}

	public void setEmp_status(String emp_status) {
		this.emp_status = emp_status;
	}
    
    
}
