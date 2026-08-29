package jsp.courier.trackingsystem.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jsp.courier.trackingsystem.enums.TrackingStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name = "tracking_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TrackingHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String location;

    private String remarks;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TrackingStatus status;

    private LocalDateTime trackingDateTime;

    // TrackingHistory → Shipment
    @ManyToOne
    @JoinColumn(name = "shipment_id", nullable = false)
    private Shipment shipment;
}






























//import java.time.LocalDateTime;
//import jakarta.persistence.*;
//import jsp.courier.trackingsystem.enums.TrackingStatus;
//import lombok.*;

//@Entity
//@Table(name = "tracking_history")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//public class TrackingHistory {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(nullable = false)
//    private String trackingNumber;
//
//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private TrackingStatus status;
//
//    private String location;
//
//    private String description;
//
//    private LocalDateTime timestamp;
//
//    // Tracking History → Shipment
//    @ManyToOne
//    @JoinColumn(name = "shipment_id", nullable = false)
//    private Shipment shipment;
//}
