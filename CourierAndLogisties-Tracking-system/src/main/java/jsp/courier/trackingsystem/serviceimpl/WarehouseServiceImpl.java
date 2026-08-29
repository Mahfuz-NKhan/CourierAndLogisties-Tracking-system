package jsp.courier.trackingsystem.serviceimpl;


import java.util.List;
import org.springframework.stereotype.Service;
import jsp.courier.trackingsystem.entity.Warehouse;
import jsp.courier.trackingsystem.repository.WarehouseRepository;
import jsp.courier.trackingsystem.service.WarehouseService;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public WarehouseServiceImpl(WarehouseRepository warehouseRepository) {
        this.warehouseRepository = warehouseRepository;
    }

    // 1. Create Warehouse
    @Override
    public Warehouse createWarehouse(Warehouse warehouse) {

        return warehouseRepository.save(warehouse);
    }

    // 2. Get All Warehouses
    @Override
    public List<Warehouse> getAllWarehouses() {

        return warehouseRepository.findAll();
    }

    // 3. Get Warehouse By ID
    @Override
    public Warehouse getWarehouseById(Long id) {

        return warehouseRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Warehouse not found with id: " + id)
                );
    }

    // 4. Get Warehouse By Location
    @Override
    public List<Warehouse> getWarehouseByLocation(String location) {

        return warehouseRepository.findByLocationIgnoreCase(location);
    }

    // 5. Get Warehouse By Capacity Greater Than
    @Override
    public List<Warehouse> getWarehouseByCapacityGreaterThan(Integer capacity) {

        return warehouseRepository.findByCapacityGreaterThan(capacity);
    }

    // 6. Update Warehouse
    @Override
    public Warehouse updateWarehouse(Long id, Warehouse warehouse) {

        Warehouse existingWarehouse = getWarehouseById(id);

        existingWarehouse.setName(warehouse.getName());
        existingWarehouse.setLocation(warehouse.getLocation());
        existingWarehouse.setCapacity(warehouse.getCapacity());

        return warehouseRepository.save(existingWarehouse);
    }

    // 7. Delete Warehouse
    @Override
    public void deleteWarehouse(Long id) {

        Warehouse existingWarehouse = getWarehouseById(id);

        warehouseRepository.delete(existingWarehouse);
    }
}