package jsp.courier.trackingsystem.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import jsp.courier.trackingsystem.entity.DeliveryAgent;
import jsp.courier.trackingsystem.repository.DeliveryAgentRepository;
import jsp.courier.trackingsystem.service.DeliveryAgentService;

@Service
public class DeliveryAgentServiceImpl
        implements DeliveryAgentService {

    private final DeliveryAgentRepository deliveryAgentRepository;

    public DeliveryAgentServiceImpl(
            DeliveryAgentRepository deliveryAgentRepository) {

        this.deliveryAgentRepository = deliveryAgentRepository;
    }

    // 1. Create Agent
    @Override
    public DeliveryAgent createAgent(DeliveryAgent deliveryAgent) {

        return deliveryAgentRepository.save(deliveryAgent);
    }

    // 2. Get All Agents
    @Override
    public List<DeliveryAgent> getAllAgents() {

        return deliveryAgentRepository.findAll();
    }

    // 3. Get Agent By ID
    @Override
    public DeliveryAgent getById(Long id) {

        return deliveryAgentRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Delivery Agent not found with ID: " + id
                    )
                );
    }

    // 4. Get Agent By Vehicle Number
    @Override
    public DeliveryAgent getByVehicleNo(String vehicleNo) {

        return deliveryAgentRepository.findByVehicleNo(vehicleNo)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Delivery Agent not found with Vehicle No: "
                        + vehicleNo
                    )
                );
    }

    // 5. Get Agent By Contact
    @Override
    public DeliveryAgent getByContact(String phone) {

        return deliveryAgentRepository.findByPhone(phone)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Delivery Agent not found with Phone: "
                        + phone
                    )
                );
    }

    // 6. Get Agents With Rating Greater Than
    @Override
    public List<DeliveryAgent> getByRatingGreaterThan(
            Double rating) {

        return deliveryAgentRepository
                .findByRatingGreaterThan(rating);
    }

    // 7. Update Agent
    @Override
    public DeliveryAgent updateAgent(
            Long id,
            DeliveryAgent deliveryAgent) {

        DeliveryAgent existingAgent = getById(id);

        existingAgent.setName(deliveryAgent.getName());
        existingAgent.setPhone(deliveryAgent.getPhone());
        existingAgent.setVehicleNo(deliveryAgent.getVehicleNo());
        existingAgent.setVehicleType(deliveryAgent.getVehicleType());
        existingAgent.setRating(deliveryAgent.getRating());
        existingAgent.setAvailable(deliveryAgent.getAvailable());

        return deliveryAgentRepository.save(existingAgent);
    }

    // 8. Update Agent Availability
    @Override
    public DeliveryAgent updateAgentAvailability(
            Long id,
            boolean available) {

        DeliveryAgent existingAgent = getById(id);

        existingAgent.setAvailable(available);

        return deliveryAgentRepository.save(existingAgent);
    }
}