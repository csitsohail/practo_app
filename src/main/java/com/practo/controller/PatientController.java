package com.practo.controller;
import com.practo.payload.PatientDto;
import com.practo.service.PatientService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    PatientService patientService;
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }
   @RequestMapping
    public ResponseEntity<PatientDto> savePatient(@RequestBody PatientDto patientDto){
        PatientDto patient=patientService.createPatient(patientDto);
        return new ResponseEntity<>(patient, HttpStatus.CREATED);
    }
}
