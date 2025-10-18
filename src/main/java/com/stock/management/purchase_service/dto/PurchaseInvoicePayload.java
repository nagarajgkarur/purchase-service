package com.stock.management.purchase_service.dto;

import java.time.LocalDateTime;

public class PurchaseInvoicePayload {
	private Long companyId;
	private String invoiceNumber;
	private LocalDateTime invoiceDate;
	private String partId;
	private int quantity;
	private double pricePerQuantity;
	private double totalPrice;
	private Boolean isStockUpdated;
	public Long getCompanyId() {
		return companyId;
	}
	public void setCompanyId(Long companyId) {
		this.companyId = companyId;
	}
	public String getInvoiceNumber() {
		return invoiceNumber;
	}
	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}
	public LocalDateTime getInvoiceDate() {
		return invoiceDate;
	}
	public void setInvoiceDate(LocalDateTime invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	public String getPartId() {
		return partId;
	}
	public void setPartId(String partId) {
		this.partId = partId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPricePerQuantity() {
		return pricePerQuantity;
	}
	public void setPricePerQuantity(double pricePerQuantity) {
		this.pricePerQuantity = pricePerQuantity;
	}
	public double getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(double totalPrice) {
		this.totalPrice = totalPrice;
	}
	public Boolean getIsStockUpdated() {
		return isStockUpdated;
	}
	public void setIsStockUpdated(Boolean isStockUpdated) {
		this.isStockUpdated = isStockUpdated;
	}
	
	
}
