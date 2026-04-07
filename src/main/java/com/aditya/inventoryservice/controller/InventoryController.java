package com.aditya.inventoryservice.controller;

import com.aditya.inventoryservice.entity.Inventory;
import com.aditya.inventoryservice.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/inventory/id")
    public Inventory findById(@PathVariable("id") Long id) {
        return inventoryService.findById(id).get();
    }

    @GetMapping("/inventory")
    public List<Inventory> findAll() {
        return inventoryService.findAll();
    }

    @PostMapping("/inventory")
    public Inventory create(@RequestBody Inventory inventory) {
        return inventoryService.create(inventory);
    }

    @DeleteMapping("/inventory/id")
    public String deleteById(@PathVariable("id") Long id) {
        inventoryService.deleteById(id);
        return "Deleted Succesfully";
    }
}
