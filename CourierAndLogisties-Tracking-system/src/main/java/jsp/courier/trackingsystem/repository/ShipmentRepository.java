package jsp.courier.trackingsystem.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import jsp.courier.trackingsystem.entity.Shipment;

public interface ShipmentRepository
        extends JpaRepository<Shipment, Long> {

    // Get By Tracking Number
    Shipment findByTrackingNumber(String trackingNumber);

    // Get By Customer
    List<Shipment> findByCustomerId(Long customerId);

    // Get By Warehouse
    List<Shipment> findByWarehouseId(Long warehouseId);

    // Get By Delivery Agent
    List<Shipment> findByDeliveryAgentId(Long deliveryAgentId);

    // Get By Source and Destination
    List<Shipment> findBySourceAndDestination(
            String source,
            String destination);

    // Get By Delivery Date
    List<Shipment> findByEstimatedDeliveryDateBetween(
            LocalDateTime start,
            LocalDateTime end);

    // Pagination + Sorting
    Page<Shipment> findAll(Pageable pageable);
}