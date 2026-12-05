package com.sp.main.DTO;

import java.time.LocalDateTime;

public class CartDto {
    private Integer cart_id;
    private Integer cus_id;
    private Integer dress_id;
    private String dress_name;
    private String dress_image;
    private Double dress_price;
    private Integer dress_stock;
    private Integer quantity;
    private Double total_price;
    private LocalDateTime created_date;
	
    public Integer getCart_id() {
		return cart_id;
	}
	public void setCart_id(Integer cart_id) {
		this.cart_id = cart_id;
	}
	public Integer getCus_id() {
		return cus_id;
	}
	public void setCus_id(Integer cus_id) {
		this.cus_id = cus_id;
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
	public String getDress_image() {
		return dress_image;
	}
	public void setDress_image(String dress_image) {
		this.dress_image = dress_image;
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
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public Double getTotal_price() {
		return total_price;
	}
	public void setTotal_price(Double total_price) {
		this.total_price = total_price;
	}
	public LocalDateTime getCreated_date() {
		return created_date;
	}
	public void setCreated_date(LocalDateTime created_date) {
		this.created_date = created_date;
	}
    
    
}
