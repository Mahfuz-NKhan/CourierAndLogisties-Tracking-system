package jsp.courier.trackingsystem.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.courier.trackingsystem.entity.DeliveryAgent;

public interface DeliveryAgentRepository
        extends JpaRepository<DeliveryAgent, Long> {

    // Get Agent By Vehicle Number
    Optional<DeliveryAgent> findByVehicleNo(String vehicleNo);

    // Get Agent By Phone Number
    Optional<DeliveryAgent> findByPhone(String phone);

    // Get Agents By Rating Greater Than
    List<DeliveryAgent> findByRatingGreaterThan(Double rating);
}