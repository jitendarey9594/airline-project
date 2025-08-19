package com.jeetu.airlineManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jeetu.airlineManagement.entity.Seat;

import java.util.List;
import java.util.Optional;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {

	List<Seat> findByFlight_FlightId(Long flightId);

	@Query("SELECT s FROM Seat s WHERE s.flight.flightId = :flightId AND s.passenger IS NULL")
	List<Seat> findAvailableSeats(Long flightId);

	boolean existsByFlight_FlightIdAndSeatNumber(Long flightId, String seatNumber);

	@Query("SELECT s FROM Seat s WHERE s.flight.flightId = :flightId AND s.checkedIn = :checkedIn")
	List<Seat> findSeatsByCheckedStatus(@Param("flightId") Long flightId, @Param("checkedIn") Character checkedIn);


	Optional<Seat> findByFlight_FlightIdAndSeatNumber(Long flightId, String seatNumber);
}
