package jsp.courier.trackingsystem.entity;

import jakarta.persistence.*;
import jsp.courier.trackingsystem.enums.PackageType;
import lombok.*;

@Entity
@Table(name = "packages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PackageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PackageType packageType;

    @Column(nullable = false)
    private boolean fragile;

    @Column(nullable = false)
    private String dimension;
    
    @OneToOne(mappedBy = "packageEntity")
    private Shipment shipment;
}