package rikkei.edu.ex03.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import rikkei.edu.ex03.model.dto.ProductDTO;
import rikkei.edu.ex03.model.entity.Product;
import rikkei.edu.ex03.service.InventoryService;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final InventoryService inventoryService;

    @PostMapping
    public Product createProduct(@Valid @RequestBody ProductDTO productDTO) {
        return inventoryService.createProduct(productDTO);
    }
}