package jsp.courier.trackingsystem.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.courier.trackingsystem.entity.TrackingHistory;
import jsp.courier.trackingsystem.enums.TrackingStatus;

public interface TrackingHistoryRepository
        extends JpaRepository<TrackingHistory, Long> {

    // Get Tracking History By Shipment Tracking Number
    List<TrackingHistory> findByShipment_TrackingNumber(
            String trackingNumber);

    // Get Tracking History By Status
    List<TrackingHistory> findByStatus(
            TrackingStatus status);
}







//import java.util.List;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import jsp.courier.trackingsystem.entity.TrackingHistory;
//import jsp.courier.trackingsystem.enums.TrackingStatus;
//
//public interface TrackingHistoryRepository
//        extends JpaRepository<TrackingHistory, Long> {
//
//    // Get By Tracking Number
//    List<TrackingHistory> findByTrackingNumber(
//            String trackingNumber);
//
//    // Get By Status
//    List<TrackingHistory> findByStatus(
//            TrackingStatus status);
//}