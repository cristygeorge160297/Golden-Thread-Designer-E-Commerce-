package com.sp.main.DTO;

public class CustomerLoginResponseDto {
	private String res;
	private int cusId;
    private String cusName;
    private String cusRole;
    private String cusPassword;
    private String cusStatus;
    
    
	
    public String getCusPassword() {
		return cusPassword;
	}
	public void setCusPassword(String cusPassword) {
		this.cusPassword = cusPassword;
	}
	public String getCusStatus() {
		return cusStatus;
	}
	public void setCusStatus(String cusStatus) {
		this.cusStatus = cusStatus;
	}
	public String getRes() {
		return res;
	}
	public void setRes(String res) {
		this.res = res;
	}
	public int getCusId() {
		return cusId;
	}
	public void setCusId(int cusId) {
		this.cusId = cusId;
	}
	public String getCusName() {
		return cusName;
	}
	public void setCusName(String cusName) {
		this.cusName = cusName;
	}
	public String getCusRole() {
		return cusRole;
	}
	public void setCusRole(String cusRole) {
		this.cusRole = cusRole;
	}
    
    

}
