package com.jeetu.airlineManagement.service;


import org.springframework.stereotype.Service;

import com.jeetu.airlineManagement.entity.Passenger;
import com.jeetu.airlineManagement.repository.PassengerRepository;

import java.util.List;

@Service
public class PassengerService {
    private final PassengerRepository passengerRepository;

    public PassengerService(PassengerRepository passengerRepository) {
        this.passengerRepository = passengerRepository;
    }

    public Passenger addPassenger(Passenger passenger) {
        return passengerRepository.save(passenger);
    }

    public Passenger getPassengerById(Long id) {
        return passengerRepository.findById(id).orElse(null);
    }

    public List<Passenger> getAllPassengers() {
        return passengerRepository.findAll();
    }

    public void deletePassenger(Long id) {
        passengerRepository.deleteById(id);
    }
}
