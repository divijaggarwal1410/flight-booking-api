package com.example.flightbooking.controller;

import com.example.flightbooking.service.FlightService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @PostMapping
    public ResponseEntity<String> createFlight(
            @RequestParam String flightNumber,
            @RequestParam int capacity) {

        flightService.createFlight(flightNumber, capacity);
        return ResponseEntity.status(201).body("Flight created");
    }

    @PostMapping("/{flightNumber}/book")
    public ResponseEntity<String> bookSeat(@PathVariable String flightNumber) {
        flightService.bookSeat(flightNumber);
        return ResponseEntity.ok("Seat booked");
    }
}