package com.jeetu.airlineManagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "passenger_services")
@IdClass(PassengerServiceId.class)
public class PassengerService {

    @Id
    @ManyToOne
    @JoinColumn(name = "passenger_id", nullable = false)
    private Passenger passenger;

    @Id
    @ManyToOne
    @JoinColumn(name = "service_id", nullable = false)
    private FlightService service;

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public FlightService getService() {
        return service;
    }

    public void setService(FlightService service) {
        this.service = service;
    }
}