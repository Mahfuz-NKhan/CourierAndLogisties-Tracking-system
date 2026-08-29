package jsp.courier.trackingsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.courier.trackingsystem.entity.PackageEntity;
import jsp.courier.trackingsystem.enums.PackageType;

public interface PackageRepository
        extends JpaRepository<PackageEntity, Long> {

    List<PackageEntity> findByPackageType(
            PackageType packageType);
}