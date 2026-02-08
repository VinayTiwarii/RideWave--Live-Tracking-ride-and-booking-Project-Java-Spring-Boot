package com.ridewave.ridewave.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ridewave.ridewave.entity.Rider;
import com.ridewave.ridewave.repository.RiderRepo;


@RestController
@RequestMapping("/rider")
public class RiderController {

    private final RiderRepo repo;

    public RiderController(RiderRepo repo) {
        this.repo = repo;
    }

    @PostMapping("/add")
    public Rider add(@RequestBody Rider r){
        return repo.save(r);
    }
}
