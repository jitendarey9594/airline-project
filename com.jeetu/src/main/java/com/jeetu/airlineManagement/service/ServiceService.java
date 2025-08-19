package com.jeetu.airlineManagement.service;


import org.springframework.stereotype.Service;

import com.jeetu.airlineManagement.entity.FlightService;
import com.jeetu.airlineManagement.repository.ServiceRepository;

import java.util.List;

@Service
public class ServiceService {
    private final ServiceRepository serviceRepository;

    public ServiceService(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public FlightService addService(FlightService service) {
        return serviceRepository.save(service);
    }

    public List<FlightService> getAllServices() {
        return serviceRepository.findAll();
    }

    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }
}