package jsp.courier.trackingsystem.dto;

import jsp.courier.trackingsystem.enums.PackageType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PackageDto {

    private Long id;

    private PackageType packageType;

    private boolean fragile;

    private String dimension;
}