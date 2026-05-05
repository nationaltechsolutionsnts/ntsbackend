package com.nts.ntswebiste.controller;

import com.nts.ntswebiste.dto.NtsEntityDto;
import com.nts.ntswebiste.service.NtsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/nts")
public class NtsController {

    @Autowired
    private NtsService ntsService;

    @PostMapping("/addEnquiry")
    public ResponseEntity<NtsEntityDto> addEnquiry(@RequestBody NtsEntityDto ntsEntity){
        NtsEntityDto saveData = ntsService.sendEnquiry(ntsEntity);
        return ResponseEntity.ok(saveData);
    }
}
