package jsp.courier.trackingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.courier.trackingsystem.entity.Payment;

public interface PaymentRepository
        extends JpaRepository<Payment, Long> {

}