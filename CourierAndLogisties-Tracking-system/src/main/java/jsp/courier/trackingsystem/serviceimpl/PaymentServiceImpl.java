package jsp.courier.trackingsystem.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import jsp.courier.trackingsystem.entity.Payment;
import jsp.courier.trackingsystem.enums.PaymentStatus;
import jsp.courier.trackingsystem.exception.PaymentNotFoundException;
import jsp.courier.trackingsystem.repository.PaymentRepository;
import jsp.courier.trackingsystem.service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(
            PaymentRepository paymentRepository) {

        this.paymentRepository = paymentRepository;
    }

    // Get All Payments
    @Override
    public List<Payment> getAllPayments() {

        return paymentRepository.findAll();
    }

    // Get Payment By ID
    @Override
    public Payment getPaymentById(Long id) {

        return paymentRepository.findById(id)
                .orElseThrow(() ->
                    new PaymentNotFoundException(
                        "Payment not found with id: " + id
                    )
                );
    }

    // Update Payment Status
    @Override
    public Payment updatePaymentStatus(
            Long id,
            PaymentStatus paymentStatus) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                    new PaymentNotFoundException(
                        "Payment not found with id: " + id
                    )
                );

        payment.setPaymentStatus(paymentStatus);

        return paymentRepository.save(payment);
    }

    // Delete Payment
    @Override
    public void deletePayment(Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                    new PaymentNotFoundException(
                        "Payment not found with id: " + id
                    )
                );

        paymentRepository.delete(payment);
    }
}