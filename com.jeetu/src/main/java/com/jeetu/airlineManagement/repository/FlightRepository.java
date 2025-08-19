package com.jeetu.airlineManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.jeetu.airlineManagement.entity.Flight;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {

    // Find flights by source and destination
    List<Flight> findBySourceAndDestination(String source, String destination);

    // Find flights by source, destination, and exact departure time
    List<Flight> findBySourceAndDestinationAndDepartureTime(
        String source, String destination, LocalDateTime departureTime);

    // Find all available flights
    @Query("SELECT f FROM Flight f WHERE f.availableSeats > 0")
    List<Flight> findAvailableFlights();
}
