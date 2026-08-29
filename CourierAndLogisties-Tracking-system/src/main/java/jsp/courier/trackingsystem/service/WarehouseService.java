package jsp.courier.trackingsystem.service;

import java.util.List;

import jsp.courier.trackingsystem.entity.Warehouse;

public interface WarehouseService {

    // Create Warehouse
    Warehouse createWarehouse(Warehouse warehouse);

    // Get All Warehouses
    List<Warehouse> getAllWarehouses();

    // Get Warehouse By ID
    Warehouse getWarehouseById(Long id);

    // Get Warehouse By Location
    List<Warehouse> getWarehouseByLocation(String location);

    // Get Warehouse By Capacity Greater Than
    List<Warehouse> getWarehouseByCapacityGreaterThan(Integer capacity);

    // Update Warehouse
    Warehouse updateWarehouse(Long id, Warehouse warehouse);

    // Delete Warehouse
    void deleteWarehouse(Long id);
}