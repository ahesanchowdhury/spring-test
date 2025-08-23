package com.xworkz.student.service;

import com.xworkz.dto.FlightBookDTO;
import org.springframework.stereotype.Service;

@Service
public class AirportServiceImpl implements  AirportService{


    public AirportServiceImpl()
    {
        System.out.println("created AirportServiceImpl..");
    }
    @Override
    public void validateAndSave(FlightBookDTO flightBookDTO) {
        //blank fill
    }
}
