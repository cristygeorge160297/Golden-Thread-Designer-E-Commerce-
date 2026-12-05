package com.sp.main.DTO;

public class EmployeeLoginResponseDto {
	   	private Integer empId;
	    private String empName;
	    private String empRole;
	    private String empPassword;
	    private String empStatus;
	    private String res;

		public Integer getEmpId() {
			return empId;
		}

		public void setEmpId(Integer empId) {
			this.empId = empId;
		}

		public String getEmpName() {
			return empName;
		}

		public void setEmpName(String empName) {
			this.empName = empName;
		}

		public String getEmpRole() {
			return empRole;
		}

		public void setEmpRole(String empRole) {
			this.empRole = empRole;
		}

		public String getEmpPassword() {
			return empPassword;
		}

		public void setEmpPassword(String empPassword) {
			this.empPassword = empPassword;
		}

		public String getEmpStatus() {
			return empStatus;
		}

		public void setEmpStatus(String empStatus) {
			this.empStatus = empStatus;
		}

		public String getRes() {
			return res;
		}

		public void setRes(String res) {
			this.res = res;
		}
	    
}
