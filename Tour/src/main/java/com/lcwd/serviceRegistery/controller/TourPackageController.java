package com.lcwd.serviceRegistery.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lcwd.serviceRegistery.dto.TourPackageDto;
import com.lcwd.serviceRegistery.service.TourPackageService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tours")
public class TourPackageController {
    private final TourPackageService tourPackageService;

    @Autowired
    public TourPackageController(TourPackageService tourPackageService) {
        this.tourPackageService = tourPackageService;
    }

    @PostMapping
    public ResponseEntity<TourPackageDto> createTourPackage(@Valid @RequestBody TourPackageDto tourPackageDto) {
        TourPackageDto savedTourPackage = tourPackageService.createTourPackage(tourPackageDto);
        return new ResponseEntity<>(savedTourPackage, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TourPackageDto>> getAllTourPackages() {
        List<TourPackageDto> tourPackages = tourPackageService.getAllTourPackages();
        return ResponseEntity.ok(tourPackages);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TourPackageDto> getTourPackageById(@PathVariable Long id) {
        TourPackageDto tourPackageDto = tourPackageService.getTourPackageById(id);
        return ResponseEntity.ok(tourPackageDto);
    }
}