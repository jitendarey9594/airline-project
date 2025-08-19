package com.jeetu.airlineManagement.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "passengers")
public class Passenger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long passengerId;

    private String name;
    private LocalDate dob;
    private String passport;
    private String address;
    private String mealPreference; // "veg" or "non-veg"
    private String wheelchair;     // "Y" or "N"
    private String infant;         // "Y" or "N"
    private String email;
    private String phone;

    @ManyToOne
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

    // Getters and setters
    public Long getPassengerId() { return passengerId; }
    public void setPassengerId(Long passengerId) { this.passengerId = passengerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }

    public String getPassport() { return passport; }
    public void setPassport(String passport) { this.passport = passport; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getMealPreference() { return mealPreference; }
    public void setMealPreference(String mealPreference) { this.mealPreference = mealPreference; }

    public String getWheelchair() { return wheelchair; }
    public void setWheelchair(String wheelchair) { this.wheelchair = wheelchair; }

    public String getInfant() { return infant; }
    public void setInfant(String infant) { this.infant = infant; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
}
