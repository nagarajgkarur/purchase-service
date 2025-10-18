package com.stock.management.purchase_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.stock.management.purchase_service.domain.Purchase;
import com.stock.management.purchase_service.dto.InventoryPayload;
import com.stock.management.purchase_service.dto.InventoryResponseEntity;
import com.stock.management.purchase_service.dto.PurchaseInvoicePayload;
import com.stock.management.purchase_service.dto.PurchaseResponse;
import com.stock.management.purchase_service.dto.PurchaseResponseEntity;
import com.stock.management.purchase_service.repository.PurchaseRepository;
import com.stock.management.purchase_service.utility.PurchaseUtility;

@Service
public class PurchaseService {
	
	@Autowired
	PurchaseRepository purchaseRepository;
	
	@Autowired
	RestTemplate restTemplate;

	
	@Autowired
	PurchaseUtility purchaseUtility;
	
	public PurchaseResponseEntity getPurchaseAllInvoice() {
		List<Purchase> purchases = purchaseRepository.findAll();
		List<PurchaseResponse> purchaseResponses = purchaseUtility.getPurchaseResponse(purchases);
		PurchaseResponseEntity purchaseResponseEntity = new PurchaseResponseEntity();
		purchaseResponseEntity.setPurchaseResponse(purchaseResponses);
		return purchaseResponseEntity;
	}

	public PurchaseResponseEntity getPurchaseInvoice(Long id) {
		Purchase purchase = purchaseRepository.findById(id).orElseThrow();
		List<Purchase> purchases = new ArrayList<Purchase>();
		purchases.add(purchase);
		List<PurchaseResponse> purchaseResponse = purchaseUtility.getPurchaseResponse(purchases);
		PurchaseResponseEntity purchaseResponseEntity = new PurchaseResponseEntity();
		purchaseResponseEntity.setPurchaseResponse(purchaseResponse);
		return purchaseResponseEntity;
	}

	public PurchaseResponseEntity createPurchaseInvoice(PurchaseInvoicePayload purchaseInvoicePayload) {
		Purchase purchase =  purchaseUtility.getPurchaseInvoice(purchaseInvoicePayload, null);
		purchase = purchaseRepository.save(purchase);
		InventoryPayload inventoryPayload = getInentoryPayload(purchase);
		InventoryResponseEntity inventoryResponseEntity =  executeInventoryHeader(inventoryPayload);
		if(inventoryResponseEntity.getInventoryResponses() != null) {
			purchase = updateStockToInventory(purchase);
		}
		List<Purchase> purchases = new ArrayList<Purchase>();
		purchases.add(purchase);
		List<PurchaseResponse> purchaseResponse = purchaseUtility.getPurchaseResponse(purchases);
		PurchaseResponseEntity purchaseResponseEntity = new PurchaseResponseEntity();
		purchaseResponseEntity.setPurchaseResponse(purchaseResponse);
		return purchaseResponseEntity;
	}

	private InventoryResponseEntity executeInventoryHeader(InventoryPayload inventoryPayload) {
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		HttpEntity<InventoryPayload> entity = new HttpEntity<InventoryPayload>(inventoryPayload,headers);
		ResponseEntity<InventoryResponseEntity> inventoryResponseEntity = restTemplate.exchange("http://stock-service/api/v1/inventory", HttpMethod.POST, entity, InventoryResponseEntity.class);
		return inventoryResponseEntity.getBody();
	}

	private InventoryPayload getInentoryPayload(Purchase purchase) {
		InventoryPayload inventoryPayload = new InventoryPayload();
		inventoryPayload.setAvailableCount(purchase.getQuantity());
		inventoryPayload.setCompanyId(purchase.getCompanyId());
		inventoryPayload.setPrice(purchase.getPricePerQuantity());
		inventoryPayload.setPartId(purchase.getPartId());
		return inventoryPayload;
	}

	private Purchase updateStockToInventory(Purchase purchase) {
		purchase.setIsStockUpdated(true);
		purchase = purchaseRepository.save(purchase);
		return purchase;
	}

	public PurchaseResponseEntity updatePurchaseInvoice(PurchaseInvoicePayload purchaseInvoicePayload, Long id) {
		Purchase purchase =  purchaseUtility.getPurchaseInvoice(purchaseInvoicePayload, id);
		List<Purchase> purchases = new ArrayList<Purchase>();
		purchases.add(purchase);
		List<PurchaseResponse> purchaseResponse = purchaseUtility.getPurchaseResponse(purchases);
		PurchaseResponseEntity purchaseResponseEntity = new PurchaseResponseEntity();
		purchaseResponseEntity.setPurchaseResponse(purchaseResponse);
		return purchaseResponseEntity;
	}

}
