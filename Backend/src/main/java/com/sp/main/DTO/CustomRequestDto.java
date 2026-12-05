package com.sp.main.DTO;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;

public class CustomRequestDto {
	private Integer request_id;
    private Integer cus_id;

    // Used only in Employee/Admin screens
    private String cus_name;
    private String cus_phone;

    @NotBlank(message = "Enter Request Title")
    private String request_title;

    @NotBlank(message = "Enter Request Description")
    private String request_description;

    private String reference_image;

    @NotBlank(message = "Enter Preferred Color")
    private String preferred_color;
    
    @NotBlank(message = "Select Preferred Size")
    private String preferred_size;
    private Double final_price;
    private LocalDate expected_delivery_date;
    private String request_status;
    private LocalDateTime created_date;
	public Integer getRequest_id() {
		return request_id;
	}
	public void setRequest_id(Integer request_id) {
		this.request_id = request_id;
	}
	public Integer getCus_id() {
		return cus_id;
	}
	public void setCus_id(Integer cus_id) {
		this.cus_id = cus_id;
	}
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
	public String getRequest_title() {
		return request_title;
	}
	public void setRequest_title(String request_title) {
		this.request_title = request_title;
	}
	public String getRequest_description() {
		return request_description;
	}
	public void setRequest_description(String request_description) {
		this.request_description = request_description;
	}
	public String getReference_image() {
		return reference_image;
	}
	public void setReference_image(String reference_image) {
		this.reference_image = reference_image;
	}
	public String getPreferred_color() {
		return preferred_color;
	}
	public void setPreferred_color(String preferred_color) {
		this.preferred_color = preferred_color;
	}
	public String getPreferred_size() {
		return preferred_size;
	}
	public void setPreferred_size(String preferred_size) {
		this.preferred_size = preferred_size;
	}
	public Double getFinal_price() {
		return final_price;
	}
	public void setFinal_price(Double final_price) {
		this.final_price = final_price;
	}
	public LocalDate getExpected_delivery_date() {
		return expected_delivery_date;
	}
	public void setExpected_delivery_date(LocalDate expected_delivery_date) {
		this.expected_delivery_date = expected_delivery_date;
	}
	public String getRequest_status() {
		return request_status;
	}
	public void setRequest_status(String request_status) {
		this.request_status = request_status;
	}
	public LocalDateTime getCreated_date() {
		return created_date;
	}
	public void setCreated_date(LocalDateTime created_date) {
		this.created_date = created_date;
	}
    
    
}
