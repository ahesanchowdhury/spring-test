package com.xworkz.student.service;

import com.xworkz.dto.FlightBookDTO;

public interface AirportService {

    void validateAndSave(FlightBookDTO flightBookDTO);
}
