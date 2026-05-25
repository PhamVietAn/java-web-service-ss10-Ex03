package rikkei.edu.ex03.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import rikkei.edu.ex03.model.dto.InventoryDTO;
import rikkei.edu.ex03.model.entity.Product;
import rikkei.edu.ex03.service.InventoryService;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/import")
    public Product importStock(@Valid @RequestBody InventoryDTO inventoryDTO) {
        return inventoryService.importStock(inventoryDTO);
    }

    @PostMapping("/export")
    public Product exportStock(@Valid @RequestBody InventoryDTO inventoryDTO) {
        return inventoryService.exportStock(inventoryDTO);
    }

    @GetMapping("/low-stock")
    public List<Product> getLowStockProducts() {
        return inventoryService.getLowStockProducts();
    }
}