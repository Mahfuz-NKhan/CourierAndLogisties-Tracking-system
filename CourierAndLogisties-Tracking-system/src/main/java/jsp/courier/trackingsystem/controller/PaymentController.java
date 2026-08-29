package jsp.courier.trackingsystem.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.courier.trackingsystem.entity.Payment;
import jsp.courier.trackingsystem.enums.PaymentStatus;
import jsp.courier.trackingsystem.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(
            PaymentService paymentService) {

        this.paymentService = paymentService;
    }

    // =====================================================
    // 1. Get All Payments
    // =====================================================

    @GetMapping
    public ResponseEntity<List<Payment>>
    getAllPayments() {

        return ResponseEntity.ok(
                paymentService.getAllPayments()
        );
    }

    // =====================================================
    // 2. Get Payment By ID
    // =====================================================

    @GetMapping("/{id}")
    public ResponseEntity<Payment>
    getPaymentById(@PathVariable Long id) {

        return ResponseEntity.ok(
                paymentService.getPaymentById(id)
        );
    }

    // =====================================================
    // 3. Update Payment Status
    // =====================================================

    @PutMapping("/{id}/status")
    public ResponseEntity<Payment>
    updatePaymentStatus(
            @PathVariable Long id,
            @RequestParam PaymentStatus paymentStatus) {

        return ResponseEntity.ok(
                paymentService.updatePaymentStatus(
                        id,
                        paymentStatus
                )
        );
    }

    // =====================================================
    // 4. Delete Payment
    // =====================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    deletePayment(@PathVariable Long id) {

        paymentService.deletePayment(id);

        return ResponseEntity.noContent().build();
    }
}