package jsp.courier.trackingsystem.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.courier.trackingsystem.entity.TrackingHistory;
import jsp.courier.trackingsystem.enums.TrackingStatus;
import jsp.courier.trackingsystem.service.TrackingHistoryService;

@RestController
@RequestMapping("/api/tracking")
public class TrackingController {

    private final TrackingHistoryService trackingService;

    public TrackingController(
            TrackingHistoryService trackingService) {

        this.trackingService = trackingService;
    }

    // =====================================================
    // 1. Get All Tracking History
    // =====================================================

    @GetMapping
    public ResponseEntity<List<TrackingHistory>>
    getAllTrackingHistory() {

        return ResponseEntity.ok(
            trackingService.getAllTrackingHistory()
        );
    }

    // =====================================================
    // 2. Get Tracking By ID
    // =====================================================

    @GetMapping("/{id}")
    public ResponseEntity<TrackingHistory>
    getTrackingById(@PathVariable Long id) {

        return ResponseEntity.ok(
            trackingService.getTrackingById(id)
        );
    }

    // =====================================================
    // 3. Get By Tracking Number
    // =====================================================

    @GetMapping("/tracking-number/{trackingNumber}")
    public ResponseEntity<List<TrackingHistory>>
    getByTrackingNumber(
            @PathVariable String trackingNumber) {

        return ResponseEntity.ok(
            trackingService.getByTrackingNumber(
                trackingNumber
            )
        );
    }

    // =====================================================
    // 4. Get By Status
    // =====================================================

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TrackingHistory>>
    getByStatus(
            @PathVariable TrackingStatus status) {

        return ResponseEntity.ok(
            trackingService.getByStatus(status)
        );
    }
}