package com.ridewave.ridewave.service;

import com.ridewave.ridewave.entity.Driver;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class MatchingService {

    private final SimpMessagingTemplate template;
    private Map<Long, Driver> drivers = new ConcurrentHashMap<>();

    public MatchingService(SimpMessagingTemplate template) {
        this.template = template;
    }

    @KafkaListener(topics = "driver-location", groupId = "ridewave")
    public void listen(Driver driver) {

        System.out.println("Driver from Kafka => " + driver.getName());

        drivers.put(driver.getId(), driver);

        // 🔥 THIS LINE SENDS DRIVER TO UI MAP
        template.convertAndSend("/topic/driver-location", driver);
    }



    public Driver nearest(double lat, double lng){
        return drivers.values().stream()
                .filter(Driver::isAvailable)
                .min(Comparator.comparing(d ->
                        Math.sqrt(Math.pow(d.getLat()-lat,2)
                                + Math.pow(d.getLng()-lng,2))
                )).orElse(null);
    }

    public void bookRide(int riderId, double lat, double lng){

        Driver driver = nearest(lat, lng);

        if(driver == null){
            template.convertAndSend("/topic/trip-status", "No Driver Available");
            return;
        }

        template.convertAndSend("/topic/trip-status",
                "Driver " + driver.getName() + " Assigned");
    }
}
