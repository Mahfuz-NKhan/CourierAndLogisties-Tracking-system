package jsp.courier.trackingsystem.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.courier.trackingsystem.entity.Warehouse;
import jsp.courier.trackingsystem.service.WarehouseService;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    // 1. Create Warehouse
    @PostMapping
    public ResponseEntity<Warehouse> createWarehouse(
            @RequestBody Warehouse warehouse) {

        Warehouse savedWarehouse =
                warehouseService.createWarehouse(warehouse);

        return new ResponseEntity<>(
                savedWarehouse,
                HttpStatus.CREATED
        );
    }

    // 2. Get All Warehouses
    @GetMapping
    public ResponseEntity<List<Warehouse>> getAllWarehouses() {

        return ResponseEntity.ok(
                warehouseService.getAllWarehouses()
        );
    }

    // 3. Get Warehouse By ID
    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getWarehouseById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                warehouseService.getWarehouseById(id)
        );
    }

    // 4. Get Warehouse By Location
    @GetMapping("/location/{location}")
    public ResponseEntity<List<Warehouse>> getWarehouseByLocation(
            @PathVariable String location) {

        return ResponseEntity.ok(
                warehouseService.getWarehouseByLocation(location)
        );
    }

    // 5. Get Warehouse By Capacity Greater Than
    @GetMapping("/capacity")
    public ResponseEntity<List<Warehouse>>
    getWarehouseByCapacityGreaterThan(
            @RequestParam Integer value) {

        return ResponseEntity.ok(
                warehouseService
                    .getWarehouseByCapacityGreaterThan(value)
        );
    }

    // 6. Update Warehouse
    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> updateWarehouse(
            @PathVariable Long id,
            @RequestBody Warehouse warehouse) {

        return ResponseEntity.ok(
                warehouseService.updateWarehouse(id, warehouse)
        );
    }

    // 7. Delete Warehouse
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWarehouse(
            @PathVariable Long id) {

        warehouseService.deleteWarehouse(id);

        return ResponseEntity.noContent().build();
    }
}