package com.jeetu.airlineManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.jeetu.airlineManagement.entity.FlightService;

import java.util.List;

@Repository
public interface ServiceRepository extends JpaRepository<FlightService, Long> {

    // Get services by flight
    List<FlightService> findByFlight_FlightId(Long flightId);

    // Find service by name
    FlightService findByName(String name);
}
