package com.xworkz.controller;

import com.xworkz.dto.FlightBookDTO;
import com.xworkz.student.service.AirportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class AirportController {


    private AirportService airportService;


    
    public AirportController(AirportService airportService)
    {
        this.airportService=airportService;
        System.out.println("Created AirportController");
    }



    public String onSave(FlightBookDTO flightBookDTO)
    {
        System.out.println("running on save in Airport Controller");
        airportService.validateAndSave(flightBookDTO);
        return "Airport";
    }
}
