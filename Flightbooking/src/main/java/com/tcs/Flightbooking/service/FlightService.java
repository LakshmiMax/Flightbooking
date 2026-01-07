package com.tcs.Flightbooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tcs.Flightbooking.entity.Flight;
import com.tcs.Flightbooking.repository.FlightRepository;

@Service
public class FlightService {
	@Autowired
    private FlightRepository flightRepository;

    public List<Flight> getFlights(
        String departureCity,
        String arrivalCity) {
        return flightRepository.findByDepartureCityAndArrivalCity(departureCity, arrivalCity);
    }
}
