package com.practo.service;

import com.practo.entity.Patient;
import com.practo.payload.PatientDto;
import com.practo.repository.PatientRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class PatientServiceImpl implements PatientService {
    private PatientRepository patientRepository;
    private ModelMapper modelMapper;
    public PatientServiceImpl(PatientRepository patientRepository, ModelMapper modelMapper) {
        this.patientRepository = patientRepository;
        this.modelMapper = modelMapper;
    }

    public PatientDto createPatient(PatientDto patientDto){
        Patient patient = mapToEntity(patientDto);
        String patientId = UUID.randomUUID().toString();
        patient.setPatientId(patientId);
        Patient saved = patientRepository.save(patient);
        return mapToDto(saved);
    }

    @Override
    public Patient mapToEntity(PatientDto patientDto) {
        Patient patient = modelMapper.map(patientDto, Patient.class);
        return patient;
    }

    @Override
    public PatientDto mapToDto(Patient patient) {
        PatientDto patientDto = modelMapper.map(patient, PatientDto.class);
        return patientDto;
    }
}
