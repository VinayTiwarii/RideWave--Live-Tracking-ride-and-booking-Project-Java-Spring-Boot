package com.ridewave.ridewave.controller;

import com.ridewave.ridewave.entity.Driver;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/driver")
public class DriverController {

    private final KafkaTemplate<String, Driver> kafkaTemplate;

    public DriverController(KafkaTemplate<String, Driver> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping("/location")
    public void update(@RequestBody Driver driver){
        kafkaTemplate.send("driver-location", driver);
    }
}
