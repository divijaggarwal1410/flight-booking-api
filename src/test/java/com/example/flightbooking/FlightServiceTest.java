package com.example.flightbooking;

import com.example.flightbooking.exception.FlightFullException;
import com.example.flightbooking.exception.FlightNotFoundException;
import com.example.flightbooking.service.FlightService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FlightServiceTest {

    @Test
    void shouldCreateFlightAndBookSuccessfully() {
        FlightService service = new FlightService();

        service.createFlight("AI101", 1);
        service.bookSeat("AI101");

        // second booking should fail
        assertThrows(FlightFullException.class, () -> {
            service.bookSeat("AI101");
        });
    }

    @Test
    void shouldThrowExceptionWhenFlightNotFound() {
        FlightService service = new FlightService();

        assertThrows(FlightNotFoundException.class, () -> {
            service.bookSeat("INVALID");
        });
    }

    @Test
    void shouldRejectInvalidFlightCreation() {
        FlightService service = new FlightService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.createFlight("", 10);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.createFlight("AI101", 0);
        });
    }
}