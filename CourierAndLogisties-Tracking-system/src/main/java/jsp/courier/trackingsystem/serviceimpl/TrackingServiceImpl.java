package jsp.courier.trackingsystem.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import jsp.courier.trackingsystem.entity.TrackingHistory;
import jsp.courier.trackingsystem.enums.TrackingStatus;
import jsp.courier.trackingsystem.exception.TrackingNotFoundException;
import jsp.courier.trackingsystem.repository.TrackingHistoryRepository;
import jsp.courier.trackingsystem.service.TrackingHistoryService;

@Service
public class TrackingServiceImpl
        implements TrackingHistoryService {

    private final TrackingHistoryRepository trackingRepository;

    public TrackingServiceImpl(
            TrackingHistoryRepository trackingRepository) {

        this.trackingRepository = trackingRepository;
    }

    // Get All Tracking History
    @Override
    public List<TrackingHistory> getAllTrackingHistory() {

        return trackingRepository.findAll();
    }

    // Get By ID
    @Override
    public TrackingHistory getTrackingById(Long id) {

        return trackingRepository.findById(id)
                .orElseThrow(() ->
                    new TrackingNotFoundException(
                        "Tracking history not found with id: "
                        + id
                    )
                );
    }

    // Get By Tracking Number
    @Override
    public List<TrackingHistory> getByTrackingNumber(
            String trackingNumber) {

        List<TrackingHistory> history =
                trackingRepository
                    .findByShipment_TrackingNumber(trackingNumber);

        if (history.isEmpty()) {

            throw new TrackingNotFoundException(
                "Tracking history not found with tracking number: "
                + trackingNumber
            );
        }

        return history;
    }

    // Get By Status
    @Override
    public List<TrackingHistory> getByStatus(
            TrackingStatus status) {

        return trackingRepository.findByStatus(status);
    }
}