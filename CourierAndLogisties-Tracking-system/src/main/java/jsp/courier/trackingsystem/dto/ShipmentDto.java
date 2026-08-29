package jsp.courier.trackingsystem.dto;

import java.time.LocalDateTime;

import jsp.courier.trackingsystem.enums.ShipmentStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentDto {

    private Long id;

    private String trackingNumber;

    private String source;

    private String destination;

    private Double weight;

    private LocalDateTime shipmentDateTime;

    private LocalDateTime estimatedDeliveryDate;

    private LocalDateTime actualDeliveryDate;

    private ShipmentStatus status;

    private Long customerId;

    private Long packageId;

    private Long paymentId;

    private Long deliveryAgentId;

    private Long warehouseId;
}