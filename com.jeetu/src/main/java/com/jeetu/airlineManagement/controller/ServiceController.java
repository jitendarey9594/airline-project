	package com.jeetu.airlineManagement.controller;
	
	
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;
	
	import com.jeetu.airlineManagement.entity.FlightService;
	import com.jeetu.airlineManagement.repository.ServiceRepository;
	
	import java.util.List;
	
	@RestController
	@RequestMapping("/api/services")
	public class ServiceController {
	
	    @Autowired
	    private ServiceRepository serviceRepository;
	
	    @GetMapping
	    public List<FlightService> getAllServices() {
	        return serviceRepository.findAll();
	    }
	
	    @GetMapping("/{id}")
	    public ResponseEntity<FlightService> getServiceById(@PathVariable Long id) {
	        return serviceRepository.findById(id)
	                .map(ResponseEntity::ok)
	                .orElse(ResponseEntity.notFound().build());
	    }
	
	    @PostMapping
	    public FlightService createService(@RequestBody FlightService flightService) {
	        return serviceRepository.save(flightService);
	    }
	
	    @PutMapping("/{id}")
	    public ResponseEntity<FlightService> updateService(@PathVariable Long id, @RequestBody FlightService serviceDetails) {
	        return serviceRepository.findById(id)
	                .map(service -> {
	                    service.setName(serviceDetails.getName());
	                    service.setType(serviceDetails.getType());
	                    service.setCategory(serviceDetails.getCategory());
	                    service.setPrice(serviceDetails.getPrice());
	                    return ResponseEntity.ok(serviceRepository.save(service));
	                })
	                .orElse(ResponseEntity.notFound().build());
	    }
	    
	    @DeleteMapping("/{id}")
	    public ResponseEntity<?> deleteService(@PathVariable Long id) {
	        return serviceRepository.findById(id)
	                .map(service -> {
	                    serviceRepository.delete(service);
	                    return ResponseEntity.ok().build();
	                })
	                .orElse(ResponseEntity.notFound().build());
	    }
	}
