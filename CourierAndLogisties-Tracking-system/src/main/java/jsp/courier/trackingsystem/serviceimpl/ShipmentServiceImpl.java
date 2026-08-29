package jsp.courier.trackingsystem.serviceimpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import jsp.courier.trackingsystem.entity.Customer;
import jsp.courier.trackingsystem.entity.DeliveryAgent;
import jsp.courier.trackingsystem.entity.Shipment;
import jsp.courier.trackingsystem.entity.Warehouse;
import jsp.courier.trackingsystem.enums.ShipmentStatus;
import jsp.courier.trackingsystem.exception.ShipmentNotFoundException;
import jsp.courier.trackingsystem.repository.CustomerRepository;
import jsp.courier.trackingsystem.repository.DeliveryAgentRepository;
import jsp.courier.trackingsystem.repository.ShipmentRepository;
import jsp.courier.trackingsystem.repository.WarehouseRepository;
import jsp.courier.trackingsystem.service.ShipmentService;

@Service
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final CustomerRepository customerRepository;
    private final DeliveryAgentRepository deliveryAgentRepository;
    private final WarehouseRepository warehouseRepository;

    public ShipmentServiceImpl(
            ShipmentRepository shipmentRepository,
            CustomerRepository customerRepository,
            DeliveryAgentRepository deliveryAgentRepository,
            WarehouseRepository warehouseRepository) {

        this.shipmentRepository = shipmentRepository;
        this.customerRepository = customerRepository;
        this.deliveryAgentRepository =
                deliveryAgentRepository;
        this.warehouseRepository =
                warehouseRepository;
    }

    // =====================================================
    // Create Shipment
    // =====================================================

    @Override
    public Shipment createShipment(Shipment shipment) {

        return shipmentRepository.save(shipment);
    }

    // =====================================================
    // Get All Shipments
    // =====================================================

    @Override
    public List<Shipment> getAllShipments() {

        return shipmentRepository.findAll();
    }

    // =====================================================
    // Get Shipment By ID
    // =====================================================

    @Override
    public Shipment getShipmentById(Long id) {

        return shipmentRepository.findById(id)
                .orElseThrow(() ->
                        new ShipmentNotFoundException(
                                "Shipment not found with id: "
                                        + id));
    }

    // =====================================================
    // Get By Tracking Number
    // =====================================================

    @Override
    public Shipment getByTrackingNumber(
            String trackingNumber) {

        Shipment shipment =
                shipmentRepository
                        .findByTrackingNumber(trackingNumber);

        if (shipment == null) {

            throw new ShipmentNotFoundException(
                    "Shipment not found with tracking number: "
                            + trackingNumber);
        }

        return shipment;
    }

    // =====================================================
    // Update Status
    // =====================================================

    @Override
    public Shipment updateStatus(
            Long id,
            ShipmentStatus status) {

        Shipment shipment = getShipmentById(id);

        shipment.setStatus(status);

        if (status == ShipmentStatus.DELIVERED) {
            shipment.setActualDeliveryDate(
                    LocalDateTime.now());
        }

        return shipmentRepository.save(shipment);
    }

    // =====================================================
    // Assign Delivery Agent
    // =====================================================

    @Override
    public Shipment assignDeliveryAgent(
            Long shipmentId,
            Long agentId) {

        Shipment shipment =
                getShipmentById(shipmentId);

        DeliveryAgent agent =
                deliveryAgentRepository.findById(agentId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Delivery Agent not found with id: "
                                                + agentId));

        shipment.setDeliveryAgent(agent);

        return shipmentRepository.save(shipment);
    }

    // =====================================================
    // Assign Warehouse
    // =====================================================

    @Override
    public Shipment assignWarehouse(
            Long shipmentId,
            Long warehouseId) {

        Shipment shipment =
                getShipmentById(shipmentId);

        Warehouse warehouse =
                warehouseRepository.findById(warehouseId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Warehouse not found with id: "
                                                + warehouseId));

        shipment.setWarehouse(warehouse);

        return shipmentRepository.save(shipment);
    }

    // =====================================================
    // Delete Shipment
    // =====================================================

    @Override
    public void deleteShipment(Long id) {

        Shipment shipment =
                getShipmentById(id);

        shipmentRepository.delete(shipment);
    }

    // =====================================================
    // Get By Customer
    // =====================================================

    @Override
    public List<Shipment> getByCustomer(
            Long customerId) {

        return shipmentRepository
                .findByCustomerId(customerId);
    }

    // =====================================================
    // Get By Warehouse
    // =====================================================

    @Override
    public List<Shipment> getByWarehouse(
            Long warehouseId) {

        return shipmentRepository
                .findByWarehouseId(warehouseId);
    }

    // =====================================================
    // Get By Delivery Agent
    // =====================================================

    @Override
    public List<Shipment> getByDeliveryAgent(
            Long agentId) {

        return shipmentRepository
                .findByDeliveryAgentId(agentId);
    }

    // =====================================================
    // Get By Source & Destination
    // =====================================================

    @Override
    public List<Shipment> getBySourceAndDestination(
            String source,
            String destination) {

        return shipmentRepository
                .findBySourceAndDestination(
                        source,
                        destination);
    }

    // =====================================================
    // Get By Delivery Date
    // =====================================================

    @Override
    public List<Shipment> getByDeliveryDate(
            LocalDate date) {

        LocalDateTime start =
                date.atStartOfDay();

        LocalDateTime end =
                date.plusDays(1).atStartOfDay();

        return shipmentRepository
                .findByEstimatedDeliveryDateBetween(
                        start,
                        end);
    }

    // =====================================================
    // Pagination + Sorting
    // =====================================================

    @Override
    public Page<Shipment> getShipmentsWithPagination(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort.Direction sortDirection =
                direction.equalsIgnoreCase("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC;

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(sortDirection, sortBy));

        return shipmentRepository
                .findAll(pageable);
    }
}