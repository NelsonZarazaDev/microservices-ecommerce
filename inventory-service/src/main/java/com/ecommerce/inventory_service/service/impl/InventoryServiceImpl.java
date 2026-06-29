package com.ecommerce.inventory_service.service.impl;

import com.ecommerce.inventory_service.dto.InventoryRequest;
import com.ecommerce.inventory_service.dto.InventoryResponse;
import com.ecommerce.inventory_service.exception.ResourceNotFoundException;
import com.ecommerce.inventory_service.mapper.InventoryMapper;
import com.ecommerce.inventory_service.model.Inventory;
import com.ecommerce.inventory_service.repository.InventoryRepository;
import com.ecommerce.inventory_service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final InventoryMapper inventoryMapper;

    @Override
    @Transactional(readOnly = true)
    public boolean isInStock(String sku, Integer quantity) {
        return inventoryRepository.findBySku(sku).
                map(inventory -> inventory.getQuantity() >= quantity)
                .orElse(false);
    }

    @Override
    @Transactional
    public InventoryResponse createInventory(InventoryRequest inventoryRequest) {
        boolean exists = inventoryRepository.existsBySku(inventoryRequest.getSku());

        if (exists) {
            throw new RuntimeException("El inventario para el SKU "+inventoryRequest.getSku()+"Ya existe");
        }

        Inventory inventory = inventoryMapper.toInventory(inventoryRequest);
        Inventory saveInventory = inventoryRepository.save(inventory);
        return inventoryMapper.toResponse(saveInventory);
    }

    @Override
    @Transactional
    public List<InventoryResponse> getAllInventory() {
        return inventoryRepository.findAll().stream().map(inventoryMapper::toResponse).toList();
    }

    @Override
    @Transactional
    public InventoryResponse updateInventory(Long id, InventoryRequest inventoryRequest) {
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Inventario","id", id));
        inventoryMapper.updateInventoryFromRequest(inventoryRequest, inventory);
        Inventory inventoryUpdate = inventoryRepository.save(inventory);
        return inventoryMapper.toResponse(inventoryUpdate);
    }

    @Override
    @Transactional
    public void deleteInventory(Long id) {
        boolean exist = inventoryRepository.existsById(id);
        if (!exist){
            throw new ResourceNotFoundException("Inventario","id", id);
        }
        inventoryRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void reduceStock(String sku, Integer quantity) {
        Inventory inventory = inventoryRepository.findBySku(sku)
                .orElseThrow(()->new RuntimeException("Producto no ecnontrado"+sku));

        if (inventory.getQuantity() < quantity){
            throw new RuntimeException("Stock insuficiente para: "+sku);
        }

        inventory.setQuantity(inventory.getQuantity()-quantity);
        inventoryRepository.save(inventory);
    }
}
