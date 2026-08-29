package jsp.courier.trackingsystem.util;

import java.util.UUID;

import org.springframework.stereotype.Component;

@Component
public class TrackingNumberGenerator {

    public String generateTrackingNumber() {

        return "TRK-" +
                UUID.randomUUID()
                    .toString()
                    .substring(0, 8)
                    .toUpperCase();
    }
}