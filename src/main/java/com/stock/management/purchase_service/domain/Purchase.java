package com.stock.management.purchase_service.domain;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
	    name = "purchase",
	    uniqueConstraints = @UniqueConstraint(columnNames = {"invoice_number", "part_id"})
	)
public class Purchase {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long purchaseId;
	@Column(nullable = false)
	private Long companyId;
	@Column(nullable = false)
	private String invoiceNumber;
	@Column(nullable = false)
	private LocalDateTime invoiceDate;
	@Column(nullable = false)
	private LocalDateTime createdAt;
	@Column(nullable = false)
	private String partId;
	@Column(nullable = false)
	private int quantity;
	@Column(nullable = false)
	private double pricePerQuantity;
	@Column(nullable = false)
	private double totalPrice;
	private Boolean isStockUpdated;
	
	public Long getPurchaseId() {
		return purchaseId;
	}
	public void setPurchaseId(Long purchaseId) {
		this.purchaseId = purchaseId;
	}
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
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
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
