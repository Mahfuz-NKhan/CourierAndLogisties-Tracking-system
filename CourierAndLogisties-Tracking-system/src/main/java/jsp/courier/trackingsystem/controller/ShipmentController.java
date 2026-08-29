package jsp.courier.trackingsystem.controller;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.courier.trackingsystem.entity.Shipment;
import jsp.courier.trackingsystem.enums.ShipmentStatus;
import jsp.courier.trackingsystem.service.ShipmentService;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

    private final ShipmentService shipmentService;

    public ShipmentController(
            ShipmentService shipmentService) {

        this.shipmentService = shipmentService;
    }

    // =====================================================
    // 1. Create Shipment
    // =====================================================

    @PostMapping
    public ResponseEntity<Shipment> createShipment(
            @RequestBody Shipment shipment) {

        Shipment savedShipment =
                shipmentService.createShipment(shipment);

        return new ResponseEntity<>(
                savedShipment,
                HttpStatus.CREATED);
    }

    // =====================================================
    // 2. Get All Shipments
    // =====================================================

    @GetMapping
    public ResponseEntity<List<Shipment>>
    getAllShipments() {

        return ResponseEntity.ok(
                shipmentService.getAllShipments());
    }

    // =====================================================
    // 3. Get By ID
    // =====================================================

    @GetMapping("/{id}")
    public ResponseEntity<Shipment>
    getShipmentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                shipmentService.getShipmentById(id));
    }

    // =====================================================
    // 4. Get By Tracking Number
    // =====================================================

    @GetMapping("/tracking/{trackingNumber}")
    public ResponseEntity<Shipment>
    getByTrackingNumber(
            @PathVariable String trackingNumber) {

        return ResponseEntity.ok(
                shipmentService
                        .getByTrackingNumber(trackingNumber));
    }

    // =====================================================
    // 5. Update Status
    // =====================================================

    @PutMapping("/{id}/status")
    public ResponseEntity<Shipment>
    updateStatus(
            @PathVariable Long id,
            @RequestParam ShipmentStatus status) {

        return ResponseEntity.ok(
                shipmentService.updateStatus(
                        id,
                        status));
    }

    // =====================================================
    // 6. Assign Delivery Agent
    // =====================================================

    @PutMapping("/{shipmentId}/agent/{agentId}")
    public ResponseEntity<Shipment>
    assignDeliveryAgent(
            @PathVariable Long shipmentId,
            @PathVariable Long agentId) {

        return ResponseEntity.ok(
                shipmentService.assignDeliveryAgent(
                        shipmentId,
                        agentId));
    }

    // =====================================================
    // 7. Assign Warehouse
    // =====================================================

    @PutMapping("/{shipmentId}/warehouse/{warehouseId}")
    public ResponseEntity<Shipment>
    assignWarehouse(
            @PathVariable Long shipmentId,
            @PathVariable Long warehouseId) {

        return ResponseEntity.ok(
                shipmentService.assignWarehouse(
                        shipmentId,
                        warehouseId));
    }

    // =====================================================
    // 8. Delete Shipment
    // =====================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    deleteShipment(
            @PathVariable Long id) {

        shipmentService.deleteShipment(id);

        return ResponseEntity.noContent().build();
    }

    // =====================================================
    // 9. Get By Customer
    // =====================================================

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Shipment>>
    getByCustomer(
            @PathVariable Long customerId) {

        return ResponseEntity.ok(
                shipmentService
                        .getByCustomer(customerId));
    }

    // =====================================================
    // 10. Get By Warehouse
    // =====================================================

    @GetMapping("/warehouse/{warehouseId}")
    public ResponseEntity<List<Shipment>>
    getByWarehouse(
            @PathVariable Long warehouseId) {

        return ResponseEntity.ok(
                shipmentService
                        .getByWarehouse(warehouseId));
    }

    // =====================================================
    // 11. Get By Delivery Agent
    // =====================================================

    @GetMapping("/agent/{agentId}")
    public ResponseEntity<List<Shipment>>
    getByDeliveryAgent(
            @PathVariable Long agentId) {

        return ResponseEntity.ok(
                shipmentService
                        .getByDeliveryAgent(agentId));
    }

    // =====================================================
    // 12. Get By Source & Destination
    // =====================================================

    @GetMapping("/route")
    public ResponseEntity<List<Shipment>>
    getBySourceAndDestination(
            @RequestParam String source,
            @RequestParam String destination) {

        return ResponseEntity.ok(
                shipmentService
                        .getBySourceAndDestination(
                                source,
                                destination));
    }

    // =====================================================
    // 13. Get By Delivery Date
    // =====================================================

    @GetMapping("/delivery-date")
    public ResponseEntity<List<Shipment>>
    getByDeliveryDate(
            @RequestParam String date) {

        LocalDate deliveryDate =
                LocalDate.parse(date);

        return ResponseEntity.ok(
                shipmentService
                        .getByDeliveryDate(deliveryDate));
    }

    // =====================================================
    // 14. Pagination + Sorting
    // =====================================================

    @GetMapping("/page")
    public ResponseEntity<Page<Shipment>>
    getShipmentsWithPagination(
            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(defaultValue = "id")
            String sortBy,

            @RequestParam(defaultValue = "asc")
            String direction) {

        return ResponseEntity.ok(
                shipmentService
                        .getShipmentsWithPagination(
                                page,
                                size,
                                sortBy,
                                direction));
    }
}