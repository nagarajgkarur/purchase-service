package com.stock.management.purchase_service.dto;

import java.util.List;

public class PurchaseResponseEntity {

	private int offset;
	private int max;
	private int totalRecords;
	private List<PurchaseResponse> purchaseResponse;
	public int getOffset() {
		return offset;
	}
	public void setOffset(int offset) {
		this.offset = offset;
	}
	public int getMax() {
		return max;
	}
	public void setMax(int max) {
		this.max = max;
	}
	public int getTotalRecords() {
		return totalRecords;
	}
	public void setTotalRecords(int totalRecords) {
		this.totalRecords = totalRecords;
	}
	public List<PurchaseResponse> getPurchaseResponse() {
		return purchaseResponse;
	}
	public void setPurchaseResponse(List<PurchaseResponse> purchaseResponse) {
		this.purchaseResponse = purchaseResponse;
	}
	
	
}
