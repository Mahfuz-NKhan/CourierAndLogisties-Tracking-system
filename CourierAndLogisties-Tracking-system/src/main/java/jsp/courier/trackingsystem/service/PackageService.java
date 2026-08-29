package jsp.courier.trackingsystem.service;

import java.util.List;

import jsp.courier.trackingsystem.entity.PackageEntity;
import jsp.courier.trackingsystem.enums.PackageType;

public interface PackageService {

    // Get All Packages
    List<PackageEntity> getAllPackages();

    // Get Package By ID
    PackageEntity getPackageById(Long id);

    // Get Package By Type
    List<PackageEntity> getPackageByType(
            PackageType packageType);
}