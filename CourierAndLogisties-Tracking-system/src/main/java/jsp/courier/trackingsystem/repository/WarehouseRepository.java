package jsp.courier.trackingsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.courier.trackingsystem.entity.Warehouse;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {

    // Get Warehouse By Location
    List<Warehouse> findByLocationIgnoreCase(String location);

    // Get Warehouse By Capacity Greater Than
    List<Warehouse> findByCapacityGreaterThan(Integer capacity);
}