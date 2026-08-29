package jsp.courier.trackingsystem.dto;

import java.time.LocalDateTime;

import jsp.courier.trackingsystem.enums.TrackingStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TrackingDto {

    private Long id;

    private String trackingNumber;

    private TrackingStatus status;

    private String location;

    private String description;

    private LocalDateTime timestamp;

    private Long shipmentId;
}