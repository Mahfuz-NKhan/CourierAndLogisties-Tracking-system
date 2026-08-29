package jsp.courier.trackingsystem.service;


import java.util.List;

import jsp.courier.trackingsystem.entity.DeliveryAgent;

public interface DeliveryAgentService {

    DeliveryAgent createAgent(DeliveryAgent deliveryAgent);

    List<DeliveryAgent> getAllAgents();

    DeliveryAgent getById(Long id);

    DeliveryAgent getByVehicleNo(String vehicleNo);

    DeliveryAgent getByContact(String phone);

    List<DeliveryAgent> getByRatingGreaterThan(Double rating);

    DeliveryAgent updateAgent(
            Long id,
            DeliveryAgent deliveryAgent);

    DeliveryAgent updateAgentAvailability(
            Long id,
            boolean available);
}