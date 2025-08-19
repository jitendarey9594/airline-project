package com.jeetu.airlineManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.jeetu.airlineManagement.entity.PassengerService;
import com.jeetu.airlineManagement.entity.PassengerServiceId;

@Repository
public interface PassengerServiceRepository extends JpaRepository<PassengerService, PassengerServiceId> {

}