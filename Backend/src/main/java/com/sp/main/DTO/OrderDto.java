package com.sp.main.DTO;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;

public class OrderDto {
	private Integer order_id;
    private Integer cus_id;
    private Double total_amount;

    @NotBlank(message = "Enter Delivery Address")
    private String delivery_address;

    @NotBlank(message = "Enter Contact Number")
    private String contact_number;

    private String order_status;
    
    private LocalDateTime order_date;
    
    private String cus_name;
    private String cus_phone;
    private Integer processed_by;
    private LocalDateTime processed_date;
    
	public String getCus_name() {
		return cus_name;
	}

	public void setCus_name(String cus_name) {
		this.cus_name = cus_name;
	}

	public String getCus_phone() {
		return cus_phone;
	}

	public void setCus_phone(String cus_phone) {
		this.cus_phone = cus_phone;
	}

	public Integer getProcessed_by() {
		return processed_by;
	}

	public void setProcessed_by(Integer processed_by) {
		this.processed_by = processed_by;
	}

	public LocalDateTime getProcessed_date() {
		return processed_date;
	}

	public void setProcessed_date(LocalDateTime processed_date) {
		this.processed_date = processed_date;
	}

	public LocalDateTime getOrder_date() {
		return order_date;
	}

	public void setOrder_date(LocalDateTime order_date) {
		this.order_date = order_date;
	}

	public Integer getOrder_id() {
		return order_id;
	}

	public void setOrder_id(Integer order_id) {
		this.order_id = order_id;
	}

	public Integer getCus_id() {
		return cus_id;
	}

	public void setCus_id(Integer cus_id) {
		this.cus_id = cus_id;
	}

	public Double getTotal_amount() {
		return total_amount;
	}

	public void setTotal_amount(Double total_amount) {
		this.total_amount = total_amount;
	}

	public String getDelivery_address() {
		return delivery_address;
	}

	public void setDelivery_address(String delivery_address) {
		this.delivery_address = delivery_address;
	}

	public String getContact_number() {
		return contact_number;
	}

	public void setContact_number(String contact_number) {
		this.contact_number = contact_number;
	}

	public String getOrder_status() {
		return order_status;
	}

	public void setOrder_status(String order_status) {
		this.order_status = order_status;
	}
    
    
}
