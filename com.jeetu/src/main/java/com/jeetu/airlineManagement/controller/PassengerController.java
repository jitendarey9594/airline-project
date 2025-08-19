package com.jeetu.airlineManagement.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.jeetu.airlineManagement.entity.Flight;
import com.jeetu.airlineManagement.entity.Passenger;
import com.jeetu.airlineManagement.repository.FlightRepository;
import com.jeetu.airlineManagement.repository.PassengerRepository;

import java.util.List;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {

    @Autowired
    private PassengerRepository passengerRepository;
    @Autowired
    private FlightRepository flightRepository;

    @GetMapping
    public List<Passenger> getAllPassengers() {
        return passengerRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Passenger> getPassengerById(@PathVariable Long id) {
        return passengerRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Passenger createPassenger(@RequestBody Passenger passenger) {
        return passengerRepository.save(passenger);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Passenger> updatePassenger(@PathVariable Long id, @RequestBody Passenger passengerDetails) {
        return passengerRepository.findById(id)
                .map(passenger -> {
                    passenger.setName(passengerDetails.getName());
                    passenger.setDob(passengerDetails.getDob());
                    passenger.setPassport(passengerDetails.getPassport());
                    passenger.setAddress(passengerDetails.getAddress());
                    passenger.setMealPreference(passengerDetails.getMealPreference());
                    passenger.setWheelchair(passengerDetails.getWheelchair());
                    passenger.setInfant(passengerDetails.getInfant());
                    passenger.setEmail(passengerDetails.getEmail());
                    passenger.setPhone(passengerDetails.getPhone());

                    // Update flight reference
                    Flight newFlight = passengerDetails.getFlight();
                    if (newFlight != null && newFlight.getFlightId() != null) {
                        Flight flight = flightRepository.findById(newFlight.getFlightId())
                                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Flight not found"));
                        passenger.setFlight(flight);
                    }

                    return ResponseEntity.ok(passengerRepository.save(passenger));
                })
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePassenger(@PathVariable Long id) {
        return passengerRepository.findById(id)
                .map(passenger -> {
                    passengerRepository.delete(passenger);
                    return ResponseEntity.ok().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
