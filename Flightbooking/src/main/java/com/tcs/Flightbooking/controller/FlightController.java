package com.tcs.Flightbooking.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tcs.Flightbooking.entity.Flight;
import com.tcs.Flightbooking.service.FlightService;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    // Endpoint to view flights between cities
    @GetMapping
    public List<Flight> getFlights(
        @RequestParam String departureCity,
        @RequestParam String arrivalCity) {
        return flightService.getFlights(departureCity, arrivalCity);
    }

    // You can add more endpoints if needed for other functionalities
}
