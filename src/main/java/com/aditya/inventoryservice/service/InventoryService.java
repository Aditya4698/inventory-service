package com.aditya.inventoryservice.service;

import com.aditya.inventoryservice.entity.Inventory;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public interface InventoryService {

    public Optional<Inventory> findById(Long id);

    public List<Inventory> findAll();

    public void deleteById(Long id);

    public Inventory create(Inventory inventory);
}
