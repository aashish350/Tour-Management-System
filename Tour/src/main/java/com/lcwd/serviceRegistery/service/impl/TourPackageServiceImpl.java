package com.lcwd.serviceRegistery.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lcwd.serviceRegistery.dto.TourPackageDto;
import com.lcwd.serviceRegistery.exception.ResourceNotFoundException;
import com.lcwd.serviceRegistery.model.TourPackage;
import com.lcwd.serviceRegistery.repository.TourPackageRepository;
import com.lcwd.serviceRegistery.service.TourPackageService;

@Service
public class TourPackageServiceImpl implements TourPackageService {
    private final TourPackageRepository tourPackageRepository;
    private final ModelMapper modelMapper;

    @Autowired
    public TourPackageServiceImpl(TourPackageRepository tourPackageRepository, ModelMapper modelMapper) {
        this.tourPackageRepository = tourPackageRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public TourPackageDto createTourPackage(TourPackageDto tourPackageDto) {
        TourPackage tourPackage = modelMapper.map(tourPackageDto, TourPackage.class);
        TourPackage savedTourPackage = tourPackageRepository.save(tourPackage);
        return modelMapper.map(savedTourPackage, TourPackageDto.class);
    }

    @Override
    public List<TourPackageDto> getAllTourPackages() {
        List<TourPackage> tourPackages = tourPackageRepository.findAll();
        return tourPackages.stream()
                .map(tourPackage -> modelMapper.map(tourPackage, TourPackageDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public TourPackageDto getTourPackageById(Long id) {
        TourPackage tourPackage = tourPackageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tour Package not found with id: " + id));
        return modelMapper.map(tourPackage, TourPackageDto.class);
    }
}