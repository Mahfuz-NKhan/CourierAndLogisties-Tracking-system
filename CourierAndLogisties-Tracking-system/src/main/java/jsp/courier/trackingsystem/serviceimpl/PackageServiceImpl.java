package jsp.courier.trackingsystem.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import jsp.courier.trackingsystem.entity.PackageEntity;
import jsp.courier.trackingsystem.enums.PackageType;
import jsp.courier.trackingsystem.exception.PackageNotFoundException;
import jsp.courier.trackingsystem.repository.PackageRepository;
import jsp.courier.trackingsystem.service.PackageService;

@Service
public class PackageServiceImpl implements PackageService {

    private final PackageRepository packageRepository;

    public PackageServiceImpl(
            PackageRepository packageRepository) {

        this.packageRepository = packageRepository;
    }

    // Get All Packages
    @Override
    public List<PackageEntity> getAllPackages() {

        return packageRepository.findAll();
    }

    // Get Package By ID
    @Override
    public PackageEntity getPackageById(Long id) {

        return packageRepository.findById(id)
                .orElseThrow(() ->
                    new PackageNotFoundException(
                        "Package not found with id: " + id
                    )
                );
    }

    // Get Package By Type
    @Override
    public List<PackageEntity> getPackageByType(
            PackageType packageType) {

        List<PackageEntity> packages =
                packageRepository.findByPackageType(
                        packageType
                );

        if (packages.isEmpty()) {

            throw new PackageNotFoundException(
                "No package found with type: "
                + packageType
            );
        }

        return packages;
    }
}