package com.sp.main.DTO;

import java.math.BigDecimal;

public class DressReportDto {
    private int dressId;
    private String dressName;
    private String dressCategory;
    private BigDecimal dressPrice;
    private int dressStock;
    private String dressStatus;
	public int getDressId() {
		return dressId;
	}
	public void setDressId(int dressId) {
		this.dressId = dressId;
	}
	public String getDressName() {
		return dressName;
	}
	public void setDressName(String dressName) {
		this.dressName = dressName;
	}
	public String getDressCategory() {
		return dressCategory;
	}
	public void setDressCategory(String dressCategory) {
		this.dressCategory = dressCategory;
	}
	public BigDecimal getDressPrice() {
		return dressPrice;
	}
	public void setDressPrice(BigDecimal dressPrice) {
		this.dressPrice = dressPrice;
	}
	public int getDressStock() {
		return dressStock;
	}
	public void setDressStock(int dressStock) {
		this.dressStock = dressStock;
	}
	public String getDressStatus() {
		return dressStatus;
	}
	public void setDressStatus(String dressStatus) {
		this.dressStatus = dressStatus;
	}
    
    
}
