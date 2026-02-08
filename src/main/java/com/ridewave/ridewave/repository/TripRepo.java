package com.ridewave.ridewave.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ridewave.ridewave.entity.Trip;

public interface TripRepo extends JpaRepository<Trip, Long> {

}
