package com.xworkz.controller;


import com.xworkz.dto.StudentDto;
import com.xworkz.student.service.EmailSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EmailController {


    @Autowired
    EmailSender emailSender;



    @GetMapping("/sendEmail")
    public String sendEmail() {
        // emailSender.mailSend(email, otp);
        emailSender.mailSend("chowdhuryahesan@gmail.com", "985hh33");
        System.out.println("Done..");

        return "resp1";
    }


     /* @PostMapping("/sendEmail")
    public String sendEmail(String email, String otp) {
       // emailSender.mailSend(email, otp);
        emailSender.mailSend("chowdhuryahesan@gmail.com", "2233");
    System.out.println("Done..");

    return "resp1";*/
    //  }






}
