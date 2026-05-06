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

            SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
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
            javaMailSender.send(simpleMailMessage);
        }catch (Exception e){
            throw new RuntimeException("Mail sending failed", e);
        }
        return ntsEntity;
    }
}
