package jsp.courier.trackingsystem.service;

import java.util.List;

import jsp.courier.trackingsystem.entity.Payment;
import jsp.courier.trackingsystem.enums.PaymentStatus;

public interface PaymentService {

    // Get All Payments
    List<Payment> getAllPayments();

    // Get Payment By ID
    Payment getPaymentById(Long id);

    // Update Payment Status
    Payment updatePaymentStatus(
            Long id,
            PaymentStatus paymentStatus);

    // Delete Payment
    void deletePayment(Long id);
}