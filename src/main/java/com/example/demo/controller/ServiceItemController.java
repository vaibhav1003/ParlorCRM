package com.example.demo.controller;

import com.example.demo.entity.ServiceItem;
import com.example.demo.service.ServiceItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salons/{salonId}/services")
public class ServiceItemController {

    private final ServiceItemService serviceItemService;

    public ServiceItemController(ServiceItemService serviceItemService) {
        this.serviceItemService = serviceItemService;
    }

    // Create a new service for this salon
//    @PostMapping
//    public ServiceItem addService(
//            @PathVariable Long salonId,
//            @RequestBody ServiceItem item
//    ) {
//        return serviceItemService.addServiceToSalon(salonId, item);
//    }

    // Get all services for salon
    @GetMapping
    public List<ServiceItem> getServices(@PathVariable Long salonId) {
        System.out.print("Good Look Parlor");
        return serviceItemService.getServicesBySalon(salonId);
    }
}
