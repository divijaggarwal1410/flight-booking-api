package com.example.flightbooking;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class FlightControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void createFlightEndpointShouldReturn201() {

        String url = "http://localhost:" + port +
                "/flights?flightNumber=AI101&capacity=2";

        ResponseEntity<String> response =
                restTemplate.postForEntity(url, null, String.class);

        assertEquals(201, response.getStatusCodeValue());
    }
}
