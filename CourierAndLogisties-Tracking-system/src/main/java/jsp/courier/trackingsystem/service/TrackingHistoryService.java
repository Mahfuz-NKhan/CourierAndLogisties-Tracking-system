package jsp.courier.trackingsystem.service;

import java.util.List;

import jsp.courier.trackingsystem.entity.TrackingHistory;
import jsp.courier.trackingsystem.enums.TrackingStatus;

public interface TrackingHistoryService {

    // Get All Tracking History
    List<TrackingHistory> getAllTrackingHistory();

    // Get By ID
    TrackingHistory getTrackingById(Long id);

    // Get By Tracking Number
    List<TrackingHistory> getByTrackingNumber(
            String trackingNumber);

    // Get By Status
    List<TrackingHistory> getByStatus(
            TrackingStatus status);
}