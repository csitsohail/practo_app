package com.practo.service;

import com.practo.entity.Doctor;
import com.practo.payload.DocDetailsResponse;
import com.practo.payload.DoctorDTO;

import java.util.List;

public interface DoctorService {
    

    DoctorDTO registerDocDetail(DoctorDTO doctorDTO);
    public Doctor mapToEntity(DoctorDTO doctorDTO);
    public DoctorDTO mapToDto(Doctor doctor);

    DoctorDTO UpdateDocDetails(String id, DoctorDTO doctorDTO);

    void DeleteDoctorDetails(String id);

    DoctorDTO GetDoctorDetails(String id);

    DocDetailsResponse getAllDocList(int pageNo, int pageSize, String sortBy, String sortDir);

    List<DoctorDTO> searchByNameOrSpecializationOrHospital(String search);
}
