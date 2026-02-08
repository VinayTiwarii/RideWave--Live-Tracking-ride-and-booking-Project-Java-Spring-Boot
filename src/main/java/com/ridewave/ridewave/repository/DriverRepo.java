package com.ridewave.ridewave.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ridewave.ridewave.entity.Driver;

public interface DriverRepo extends JpaRepository<Driver, Long> {

	Driver save(Driver d);

}
