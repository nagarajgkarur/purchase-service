package com.stock.management.purchase_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stock.management.purchase_service.dto.PurchaseInvoicePayload;
import com.stock.management.purchase_service.dto.PurchaseResponseEntity;
import com.stock.management.purchase_service.service.PurchaseService;

@RestController
@RequestMapping("/api/v1/purchase")
public class PurchaseController {
	
	@Autowired
	PurchaseService purchaseService;
	
	@GetMapping("")
	public ResponseEntity<PurchaseResponseEntity> getPurchaseAllInvoice(){
		PurchaseResponseEntity purchaseResponseEntity = purchaseService.getPurchaseAllInvoice();
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(purchaseResponseEntity);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<PurchaseResponseEntity> getPurchaseInvoice(@PathVariable Long id){
		PurchaseResponseEntity purchaseResponseEntity = purchaseService.getPurchaseInvoice(id);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(purchaseResponseEntity);
	}
	
	@PostMapping("")
	public ResponseEntity<PurchaseResponseEntity> createPurchaseInvoice(@RequestBody PurchaseInvoicePayload purchaseInvoicePayload){
		PurchaseResponseEntity purchaseResponseEntity = purchaseService.createPurchaseInvoice(purchaseInvoicePayload);
		return ResponseEntity.status(HttpStatus.CREATED).body(purchaseResponseEntity);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<PurchaseResponseEntity> updatePurchaseInvoice(@RequestBody PurchaseInvoicePayload purchaseInvoicePayload,Long id){
		PurchaseResponseEntity purchaseResponseEntity = purchaseService.updatePurchaseInvoice(purchaseInvoicePayload,id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(purchaseResponseEntity);
	}

}
