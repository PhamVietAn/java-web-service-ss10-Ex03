package rikkei.edu.ex03.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import rikkei.edu.ex03.model.dto.WarehouseKeeperDTO;
import rikkei.edu.ex03.model.entity.WarehouseKeeper;
import rikkei.edu.ex03.service.InventoryService;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
public class WarehouseKeeperController {

    private final InventoryService inventoryService;

    @PostMapping
    public WarehouseKeeper createKeeper(@Valid @RequestBody WarehouseKeeperDTO warehouseKeeperDTO) {
        return inventoryService.createKeeper(warehouseKeeperDTO);
    }
}