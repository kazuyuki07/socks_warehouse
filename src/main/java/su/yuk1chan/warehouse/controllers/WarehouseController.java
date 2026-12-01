package su.yuk1chan.warehouse.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import su.yuk1chan.warehouse.dto.PagedResponse;
import su.yuk1chan.warehouse.dto.WarehouseDTO;
import su.yuk1chan.warehouse.mapper.WarehouseMapper;
import su.yuk1chan.warehouse.service.WarehouseService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/warehouse")
public class WarehouseController {
    private final WarehouseService warehouseService;
    private final WarehouseMapper warehouseMapper;

    @GetMapping
    public PagedResponse<WarehouseDTO> getWarehouse(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String sort) {
        return warehouseService.getWarehouse(page, size, userId, sort);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WarehouseDTO createNewWarehouse(@RequestBody WarehouseDTO warehouseDTO) {
        return warehouseMapper.warehouseToWarehouseDTO(warehouseService.createNewWarehouse(warehouseDTO));
    }

    @PutMapping("/{id}")
    public WarehouseDTO fullUpdateWarehouse(@PathVariable Long id, @RequestBody WarehouseDTO warehouseDTO) {
        return warehouseMapper.warehouseToWarehouseDTO(warehouseService.fullUpdateWarehouseById(id, warehouseDTO));
    }

    @PatchMapping("/{id}")
    public WarehouseDTO partUpdateWarehouse(@PathVariable Long id, @RequestBody WarehouseDTO warehouseDTO) {
        return warehouseMapper.warehouseToWarehouseDTO(warehouseService.partUpdateWarehouseById(id, warehouseDTO));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteWarehouseById(@PathVariable Long id) {
        warehouseService.deleteWarehouseById(id);
    }
}
