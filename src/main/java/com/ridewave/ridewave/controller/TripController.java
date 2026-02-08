package com.ridewave.ridewave.controller;

import com.ridewave.ridewave.service.MatchingService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*") 
@RestController
@RequestMapping("/trip")
public class TripController {

    private final MatchingService matchingService;

    public TripController(MatchingService matchingService) {
        this.matchingService = matchingService;
    }

    @PostMapping("/book")
    public String book(@RequestParam int riderId,
                       @RequestParam double lat,
                       @RequestParam double lng){

        matchingService.bookRide(riderId, lat, lng);
        return "Ride Requested";
    }
}
