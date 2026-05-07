package com.nts.ntswebiste.service.impl;

import com.nts.ntswebiste.dto.NtsEntityDto;
import com.nts.ntswebiste.service.NtsService;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class NtsServiceImpl implements NtsService {


    @Override
    public NtsEntityDto sendEnquiry(NtsEntityDto ntsEntity) {

        String url = "https://script.google.com/macros/s/AKfycbzEOBMijQArrohDTm5PGSwOvNySw6GbFDsrupmbb_CMF-JE4eKotCTh1a0EGF6Ags3mkA/exec";

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<NtsEntityDto> request =
                new HttpEntity<>(ntsEntity, headers);

        restTemplate.postForEntity(url, request, String.class);

        System.out.println("ENQUIRY SAVED TO GOOGLE SHEET");

        return ntsEntity;
    }
}
