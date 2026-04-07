package com.aditya.inventoryservice.repository;

import com.aditya.inventoryservice.entity.Inventory;
import org.springframework.data.repository.CrudRepository;

public interface InventoryRepository extends CrudRepository<Inventory, Long> {
}
