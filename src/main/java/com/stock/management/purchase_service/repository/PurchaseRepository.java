package com.stock.management.purchase_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.stock.management.purchase_service.domain.Purchase;

@Repository
public interface PurchaseRepository extends JpaRepository<Purchase, Long>{

}
