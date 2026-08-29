package jsp.courier.trackingsystem.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.courier.trackingsystem.entity.DeliveryAgent;
import jsp.courier.trackingsystem.service.DeliveryAgentService;

@RestController
@RequestMapping("/api/delivery-agents")
public class DeliveryAgentController {

    private final DeliveryAgentService deliveryAgentService;

    public DeliveryAgentController(DeliveryAgentService deliveryAgentService) {
        this.deliveryAgentService = deliveryAgentService;
    }
    

    // 1. Create Agent
    @PostMapping
    public ResponseEntity<DeliveryAgent> createAgent(@RequestBody DeliveryAgent deliveryAgent) {

        DeliveryAgent savedAgent =deliveryAgentService.createAgent(deliveryAgent);

        return new ResponseEntity<>(savedAgent, HttpStatus.CREATED);
    }
    

    // 2. Get All Agents
    @GetMapping
    public ResponseEntity<List<DeliveryAgent>> getAllAgents() {

        return ResponseEntity.ok(deliveryAgentService.getAllAgents());
    }

    
    // 3. Get Agent By ID
    @GetMapping("/{id}")
    public ResponseEntity<DeliveryAgent> getById(@PathVariable Long id) {

        return ResponseEntity.ok(deliveryAgentService.getById(id));
    }
    

    // 4. Get Agent By Vehicle Number
    @GetMapping("/vehicle/{vehicleNo}")
    public ResponseEntity<DeliveryAgent> getByVehicleNo(@PathVariable String vehicleNo) {

        return ResponseEntity.ok(deliveryAgentService.getByVehicleNo(vehicleNo));
    }

    
    // 5. Get Agent By Contact Number
    @GetMapping("/contact/{phone}")
    public ResponseEntity<DeliveryAgent> getByContact(@PathVariable String phone) {

        return ResponseEntity.ok(deliveryAgentService.getByContact(phone));
    }
    

    // 6. Get Agents With Rating Greater Than
    @GetMapping("/rating/{rating}")
    public ResponseEntity<List<DeliveryAgent>> getByRatingGreaterThan(@PathVariable Double rating) {

        return ResponseEntity.ok(deliveryAgentService.getByRatingGreaterThan(rating));
    }
    

    // 7. Update Agent
    @PutMapping("/{id}")
    public ResponseEntity<DeliveryAgent> updateAgent(@PathVariable Long id,@RequestBody DeliveryAgent deliveryAgent) {

        return ResponseEntity.ok(deliveryAgentService.updateAgent(id, deliveryAgent));
    }

    // 8. Update Agent Availability
    @PatchMapping("/{id}/availability")
    public ResponseEntity<DeliveryAgent> updateAgentAvailability(@PathVariable Long id,@RequestParam boolean available) {

        return ResponseEntity.ok(deliveryAgentService.updateAgentAvailability(id, available));
    }
}