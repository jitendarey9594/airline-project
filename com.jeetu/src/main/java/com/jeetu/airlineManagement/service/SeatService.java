package com.jeetu.airlineManagement.service;


import org.springframework.stereotype.Service;

import com.jeetu.airlineManagement.entity.Passenger;
import com.jeetu.airlineManagement.entity.Seat;
import com.jeetu.airlineManagement.repository.SeatRepository;

import java.util.List;

@Service
public class SeatService {
    private final SeatRepository seatRepository;

    public SeatService(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    public Seat addSeat(Seat seat) {
        return seatRepository.save(seat);
    }

    public List<Seat> getAvailableSeats(Long flightId) {
        return seatRepository.findAvailableSeats(flightId);
    }

    public boolean isSeatAvailable(Long flightId, String seatNumber) {
        return seatRepository.findByFlight_FlightIdAndSeatNumber(flightId, seatNumber)
                .map(seat -> seat.getPassenger() == null)
                .orElse(false);
    }

    public void assignPassengerToSeat(Long seatId, Passenger passenger) {
        Seat seat = seatRepository.findById(seatId).orElseThrow();
        seat.setPassenger(passenger);
        seatRepository.save(seat);
    }
}
