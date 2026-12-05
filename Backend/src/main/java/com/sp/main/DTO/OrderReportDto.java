package com.sp.main.DTO;

import java.math.BigDecimal;

public class OrderReportDto {
    private int orderId;
    private String customerName;
    private BigDecimal totalAmount;
    private String orderStatus;
    private String processedEmployee;
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}
	public String getProcessedEmployee() {
		return processedEmployee;
	}
	public void setProcessedEmployee(String processedEmployee) {
		this.processedEmployee = processedEmployee;
	}
    
    
}
