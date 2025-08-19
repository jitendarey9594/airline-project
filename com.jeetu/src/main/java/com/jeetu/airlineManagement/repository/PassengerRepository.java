package com.jeetu.airlineManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.jeetu.airlineManagement.entity.Passenger;

import java.util.List;

@Repository
public interface PassengerRepository extends JpaRepository<Passenger, Long> {

    // Find all passengers of a specific flight
	List<Passenger> findByFlight_FlightId(Long flightId);

    // Find passenger by email (optional, if you store email)
    Passenger findByEmail(String email);
}
