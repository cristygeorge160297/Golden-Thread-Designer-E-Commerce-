package com.sp.main.DTO;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DressDto {
    private Integer dress_id;

    @NotBlank(message = "Enter Dress Name")
    private String dress_name;

    @NotBlank(message = "Select Category")
    private String dress_category;

    @NotBlank(message = "Select Size")
    private String dress_size;

    @NotBlank(message = "Enter Color")
    private String dress_color;

    @NotNull(message = "Enter Price")
    private Double dress_price;

    @NotNull(message = "Enter Stock")
    private Integer dress_stock;

    private String dress_description;
    private String dress_image;
    private String dress_status;
    private LocalDateTime created_date;
    
	
    public LocalDateTime getCreated_date() {
		return created_date;
	}
	public void setCreated_date(LocalDateTime created_date) {
		this.created_date = created_date;
	}
	public Integer getDress_id() {
		return dress_id;
	}
	public void setDress_id(Integer dress_id) {
		this.dress_id = dress_id;
	}
	public String getDress_name() {
		return dress_name;
	}
	public void setDress_name(String dress_name) {
		this.dress_name = dress_name;
	}
	public String getDress_category() {
		return dress_category;
	}
	public void setDress_category(String dress_category) {
		this.dress_category = dress_category;
	}
	public String getDress_size() {
		return dress_size;
	}
	public void setDress_size(String dress_size) {
		this.dress_size = dress_size;
	}
	public String getDress_color() {
		return dress_color;
	}
	public void setDress_color(String dress_color) {
		this.dress_color = dress_color;
	}
	public Double getDress_price() {
		return dress_price;
	}
	public void setDress_price(Double dress_price) {
		this.dress_price = dress_price;
	}
	public Integer getDress_stock() {
		return dress_stock;
	}
	public void setDress_stock(Integer dress_stock) {
		this.dress_stock = dress_stock;
	}
	public String getDress_description() {
		return dress_description;
	}
	public void setDress_description(String dress_description) {
		this.dress_description = dress_description;
	}
	public String getDress_image() {
		return dress_image;
	}
	public void setDress_image(String dress_image) {
		this.dress_image = dress_image;
	}
	public String getDress_status() {
		return dress_status;
	}
	public void setDress_status(String dress_status) {
		this.dress_status = dress_status;
	}
    
    
}
