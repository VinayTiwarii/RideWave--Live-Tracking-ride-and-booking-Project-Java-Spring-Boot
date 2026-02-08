package com.ridewave.ridewave.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ridewave.ridewave.entity.Driver;
import com.ridewave.ridewave.repository.DriverRepo;


@Service
public class DriverService {

    private DriverRepo repo;
    private KafkaTemplate<String, Driver> kafka;

    
    public DriverService() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Driver update(Driver d){
        Driver saved = repo.save(d);
        kafka.send("driver-location", saved);
        return saved;
    }
}
