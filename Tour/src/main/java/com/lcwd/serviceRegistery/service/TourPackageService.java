package com.lcwd.serviceRegistery.service;

import java.util.List;

import com.lcwd.serviceRegistery.dto.TourPackageDto;

public interface TourPackageService {
    TourPackageDto createTourPackage(TourPackageDto tourPackageDto);
    List<TourPackageDto> getAllTourPackages();
    TourPackageDto getTourPackageById(Long id);
}