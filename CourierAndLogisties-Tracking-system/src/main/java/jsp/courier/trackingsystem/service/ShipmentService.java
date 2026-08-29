package jsp.courier.trackingsystem.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;

import jsp.courier.trackingsystem.entity.Shipment;
import jsp.courier.trackingsystem.enums.ShipmentStatus;

public interface ShipmentService {

    // Create
    Shipment createShipment(Shipment shipment);

    // Get All
    List<Shipment> getAllShipments();

    // Get By ID
    Shipment getShipmentById(Long id);

    // Get By Tracking Number
    Shipment getByTrackingNumber(String trackingNumber);

    // Update Status
    Shipment updateStatus(
            Long id,
            ShipmentStatus status);

    // Assign Delivery Agent
    Shipment assignDeliveryAgent(
            Long shipmentId,
            Long agentId);

    // Assign Warehouse
    Shipment assignWarehouse(
            Long shipmentId,
            Long warehouseId);

    // Delete
    void deleteShipment(Long id);

    // Get By Customer
    List<Shipment> getByCustomer(Long customerId);

    // Get By Warehouse
    List<Shipment> getByWarehouse(Long warehouseId);

    // Get By Delivery Agent
    List<Shipment> getByDeliveryAgent(Long agentId);

    // Source + Destination
    List<Shipment> getBySourceAndDestination(
            String source,
            String destination);

    // Delivery Date
    List<Shipment> getByDeliveryDate(
            LocalDate date);

    // Pagination + Sorting
    Page<Shipment> getShipmentsWithPagination(
            int page,
            int size,
            String sortBy,
            String direction);
}