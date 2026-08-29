package jsp.courier.trackingsystem.dto;

import java.time.LocalDateTime;

import jsp.courier.trackingsystem.enums.PaymentMethod;
import jsp.courier.trackingsystem.enums.PaymentStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDto {

    private Long id;

    private Double amount;

    private PaymentMethod paymentMethod;

    private PaymentStatus paymentStatus;

    private LocalDateTime paymentDateTime;
}