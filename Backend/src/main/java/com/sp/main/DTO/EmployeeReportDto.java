package com.sp.main.DTO;

public class EmployeeReportDto {
    private int empId;
    private String empName;
    private String empRole;
    private int processedOrders;
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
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
	public int getProcessedOrders() {
		return processedOrders;
	}
	public void setProcessedOrders(int processedOrders) {
		this.processedOrders = processedOrders;
	}
    
    
}
