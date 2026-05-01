package com.example.flightbooking.service;

import com.example.flightbooking.exception.FlightFullException;
import com.example.flightbooking.exception.FlightNotFoundException;
import com.example.flightbooking.model.Flight;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class FlightService {

    private final ConcurrentHashMap<String, Flight> flights = new ConcurrentHashMap<>();

    public void createFlight(String flightNumber, int capacity) {

        if (flightNumber == null || flightNumber.isBlank()) {
            throw new IllegalArgumentException("Flight number cannot be empty");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be > 0");
        }

        flights.put(flightNumber, new Flight(flightNumber, capacity));
    }

    public void bookSeat(String flightNumber) {

        Flight flight = flights.get(flightNumber);

        if (flight == null) {
            throw new FlightNotFoundException("Flight not found");
        }

        boolean booked = flight.bookSeat();

        if (!booked) {
            throw new FlightFullException("Flight is full");
        }
    }
}