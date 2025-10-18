package com.stock.management.purchase_service.utility;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.stock.management.purchase_service.domain.Purchase;
import com.stock.management.purchase_service.dto.ProductResponseEntity;
import com.stock.management.purchase_service.dto.PurchaseInvoicePayload;
import com.stock.management.purchase_service.dto.PurchaseResponse;
import com.stock.management.purchase_service.exception.MandatoryParameterMissing;
import com.stock.management.purchase_service.repository.PurchaseRepository;

@Component
public class PurchaseUtility {
	
	@Autowired
	PurchaseRepository purchaseRepository;
	
	@Autowired
	RestTemplate restTemplate;

	public List<PurchaseResponse> getPurchaseResponse(List<Purchase> purchases) {
		List<PurchaseResponse> purchaseResponses = purchases.stream().map(e->getPurchaseResponse(e)).collect(Collectors.toList());
		return purchaseResponses;
	}
	
	public PurchaseResponse getPurchaseResponse(Purchase purchase) {
		PurchaseResponse purchaseResponse = new PurchaseResponse();
		purchaseResponse.setInvoiceNumber(purchase.getInvoiceNumber());
		purchaseResponse.setInvoiceDate(purchase.getInvoiceDate());
		purchaseResponse.setCompanyId(purchase.getCompanyId());
		purchaseResponse.setCreatedAt(purchase.getCreatedAt());
		purchaseResponse.setPartId(purchase.getPartId());
		purchaseResponse.setPricePerQuantity(purchase.getPricePerQuantity());
		purchaseResponse.setQuantity(purchase.getQuantity());
		purchaseResponse.setTotalPrice(purchase.getTotalPrice());
		purchaseResponse.setPurchaseId(purchase.getPurchaseId());
		purchaseResponse.setIsStockUpdated(purchase.getIsStockUpdated());
		return purchaseResponse;
	}
	
	public Purchase getPurchaseInvoice(PurchaseInvoicePayload purchaseInvoicePayload,Long id) {
		Purchase purchase = null;
		if(id==null) {
			purchase = new Purchase();
			validatePurchaseInvoicePayload(purchaseInvoicePayload);
			purchase.setCreatedAt(LocalDateTime.now());
		}else {
			purchase = purchaseRepository.findById(id).orElseThrow();
		}
		
		if(purchaseInvoicePayload.getInvoiceDate() != null) {
			purchase.setInvoiceDate(purchaseInvoicePayload.getInvoiceDate());
		}
		if(StringUtils.isNotBlank(purchaseInvoicePayload.getInvoiceNumber())) {
			purchase.setInvoiceNumber(purchaseInvoicePayload.getInvoiceNumber());
		}
		
		if(StringUtils.isNotBlank(purchaseInvoicePayload.getPartId())) {
			String partId = purchaseInvoicePayload.getPartId();
			ProductResponseEntity productResponseEntity = restTemplate.getForObject("http://product-service/api/v1/product/search?partId="+partId, ProductResponseEntity.class);
			if(productResponseEntity.getProducts() == null) {
				throw new MandatoryParameterMissing("Invalid mandatory parameter", "partId");
			}
			purchase.setPartId(purchaseInvoicePayload.getPartId());
		}
		if(purchaseInvoicePayload.getCompanyId() !=null) {
			purchase.setCompanyId(purchaseInvoicePayload.getCompanyId());
		}
		
		int quantity = purchaseInvoicePayload.getQuantity();
		purchase.setQuantity(quantity);
		double pricePerQuantity = purchaseInvoicePayload.getPricePerQuantity();
		purchase.setPricePerQuantity(pricePerQuantity);
		purchase.setTotalPrice(pricePerQuantity*quantity);
		return purchase;
	}

	private void validatePurchaseInvoicePayload(PurchaseInvoicePayload purchaseInvoicePayload) {
		if(purchaseInvoicePayload.getCompanyId() == null) {
			throw new MandatoryParameterMissing("Mandatory parameter missing", "companyId");
		}
		if(purchaseInvoicePayload.getInvoiceDate() == null) {
			throw new MandatoryParameterMissing("Mandatory parameter missing", "invoiceDate");
		}
		if(StringUtils.isBlank(purchaseInvoicePayload.getInvoiceNumber())) {
			throw new MandatoryParameterMissing("Mandatory parameter missing", "invoiceNumber");
		}
		if(StringUtils.isBlank(purchaseInvoicePayload.getPartId())) {
			throw new MandatoryParameterMissing("Mandatory parameter missing", "partId");
		}
		
	}
	

}
