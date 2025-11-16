package com.example.demo.service;


import com.example.demo.entity.Salon;
import com.example.demo.entity.ServiceItem;
import com.example.demo.repository.SalonRepository;
import com.example.demo.repository.ServiceItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceItemService {

    private final ServiceItemRepository serviceRepo;
    private final SalonRepository salonRepo;

    public ServiceItemService(ServiceItemRepository serviceRepo, SalonRepository salonRepo) {
        this.serviceRepo = serviceRepo;
        this.salonRepo = salonRepo;
    }

    // Add a new service to salon
//    public ServiceItem addServiceToSalon(Long salonId, ServiceItem item) {
//        Salon salon = salonRepo.findById(salonId)
//                .orElseThrow(() -> new RuntimeException("Salon not found"));
//
//        item.setSalon(salon);
//        return serviceRepo.save(item);
//    }

    // Get all services of a salon
    public List<ServiceItem> getServicesBySalon(Long salonId) {
        return serviceRepo.findBySalonId(salonId);
    }
}


