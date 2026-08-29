package jsp.courier.trackingsystem.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jsp.courier.trackingsystem.entity.PackageEntity;
import jsp.courier.trackingsystem.enums.PackageType;
import jsp.courier.trackingsystem.service.PackageService;

@RestController
@RequestMapping("/api/packages")
public class PackageController {

    private final PackageService packageService;

    public PackageController(
            PackageService packageService) {

        this.packageService = packageService;
    }

    // =====================================================
    // 1. Get All Packages
    // =====================================================

    @GetMapping
    public ResponseEntity<List<PackageEntity>>
    getAllPackages() {

        return ResponseEntity.ok(
                packageService.getAllPackages()
        );
    }

    // =====================================================
    // 2. Get Package By ID
    // =====================================================

    @GetMapping("/{id}")
    public ResponseEntity<PackageEntity>
    getPackageById(@PathVariable Long id) {

        return ResponseEntity.ok(
                packageService.getPackageById(id)
        );
    }

    // =====================================================
    // 3. Get Package By Type
    // =====================================================

    @GetMapping("/type/{packageType}")
    public ResponseEntity<List<PackageEntity>>
    getPackageByType(
            @PathVariable PackageType packageType) {

        return ResponseEntity.ok(
                packageService.getPackageByType(
                        packageType
                )
        );
    }
}