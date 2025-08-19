package com.jeetu.airlineManagement.entity;
import jakarta.persistence.*;

import java.io.Serializable;
import java.io.Serializable;
import java.util.Objects;
public class PassengerServiceId implements Serializable {

    private Passenger passenger;
    private FlightService service;

    public PassengerServiceId() {}

    public PassengerServiceId(Passenger passenger, FlightService service) {
        this.passenger = passenger;
        this.service = service;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PassengerServiceId)) return false;
        PassengerServiceId that = (PassengerServiceId) o;
        return Objects.equals(passenger, that.passenger) &&
               Objects.equals(service, that.service);
    }

    @Override
    public int hashCode() {
        return Objects.hash(passenger, service);
    }
}

