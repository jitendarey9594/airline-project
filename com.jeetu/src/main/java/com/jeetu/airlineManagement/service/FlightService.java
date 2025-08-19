package com.jeetu.airlineManagement.service;

import org.springframework.stereotype.Service;
import com.jeetu.airlineManagement.entity.Flight;
import com.jeetu.airlineManagement.repository.FlightRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FlightService {
    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public Flight addFlight(Flight flight) {
        return flightRepository.save(flight);
    }

    public List<Flight> searchFlights(String source, String destination, LocalDateTime departureTime) {
        return flightRepository.findBySourceAndDestinationAndDepartureTime(source, destination, departureTime);
    }

    public Flight getFlightById(Long id) {
        return flightRepository.findById(id).orElse(null);
    }

    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public void deleteFlight(Long id) {
        flightRepository.deleteById(id);
    }
}
