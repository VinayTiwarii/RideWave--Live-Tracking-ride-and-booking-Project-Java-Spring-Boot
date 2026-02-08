package com.ridewave.ridewave.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ridewave.ridewave.entity.Rider;

public interface RiderRepo extends JpaRepository<Rider, Long>{

}
