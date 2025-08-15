package com.practo.service;

import com.practo.entity.Patient;
import com.practo.payload.PatientDto;

public interface PatientService {
    public PatientDto createPatient(PatientDto patientDto);
    public Patient mapToEntity(PatientDto patientDto);
    public PatientDto mapToDto(Patient patient);
}
