package com.nts.ntswebiste.service.impl;

import com.nts.ntswebiste.dto.NtsEntityDto;
import com.nts.ntswebiste.service.NtsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NtsServiceImpl implements NtsService {

    @Autowired
    private JavaMailSender javaMailSender;

    @Override
    public NtsEntityDto sendEnquiry(NtsEntityDto ntsEntity) {

        try {

            System.out.println("MAIL METHOD STARTED");

            SimpleMailMessage simpleMailMessage = new SimpleMailMessage();

            simpleMailMessage.setFrom("nationaltechsolutionsnts@gmail.com");
            simpleMailMessage.setTo("surakshasuraksha95@gmail.com");
            simpleMailMessage.setSubject("Student is interested");

            simpleMailMessage.setText(
                    "You have received a new enquiry:\n\n" +
                            "Name: " + ntsEntity.getName() + "\n" +
                            "Email: " + ntsEntity.getEmail() + "\n" +
                            "Phone: " + ntsEntity.getPhonenumber() + "\n" +
                            "Course: " + ntsEntity.getCourse() + "\n" +
                            "City: " + ntsEntity.getCity()
            );

            System.out.println("BEFORE SENDING MAIL");

            javaMailSender.send(simpleMailMessage);

            System.out.println("MAIL SENT SUCCESSFULLY");

            return ntsEntity;

        } catch (Exception e) {

            System.out.println("MAIL ERROR OCCURRED");
            e.printStackTrace();

            throw new RuntimeException(e);
        }
    }
}
