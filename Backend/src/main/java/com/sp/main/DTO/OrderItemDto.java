package com.sp.main.DTO;

import java.time.LocalDateTime;

public class OrderItemDto {
	private Integer order_item_id;
	private Integer order_id;
	private Integer dress_id;
	private String dress_name;
	private String dress_image;
	private Double dress_price;
	private Integer quantity;
	private Double total_price;
	private LocalDateTime order_date;
	private String order_status;
	private String delivery_address;
	private String contact_number;
	private Double total_amount;
	
	public Integer getOrder_item_id() {
		return order_item_id;
	}
	public void setOrder_item_id(Integer order_item_id) {
		this.order_item_id = order_item_id;
	}
	public Integer getOrder_id() {
		return order_id;
	}
	public void setOrder_id(Integer order_id) {
		this.order_id = order_id;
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
	public LocalDateTime getOrder_date() {
		return order_date;
	}
	public void setOrder_date(LocalDateTime order_date) {
		this.order_date = order_date;
	}
	public String getOrder_status() {
		return order_status;
	}
	public void setOrder_status(String order_status) {
		this.order_status = order_status;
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
	public Double getTotal_amount() {
		return total_amount;
	}
	public void setTotal_amount(Double total_amount) {
		this.total_amount = total_amount;
	}
	
	
}
