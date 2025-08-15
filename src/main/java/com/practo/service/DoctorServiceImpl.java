package com.practo.service;
import com.practo.entity.Doctor;
import com.practo.exceptionpackage.ResourceNotFound;
import com.practo.payload.DocDetailsResponse;
import com.practo.payload.DoctorDTO;
import com.practo.repository.DoctorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DoctorServiceImpl implements DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public DoctorDTO registerDocDetail(DoctorDTO doctorDTO) {
        String id = UUID.randomUUID().toString();
        doctorDTO.setDocId(id);
        Doctor docEntity = mapToEntity(doctorDTO);
        Doctor savedDoc = doctorRepository.save(docEntity);
        return mapToDto(savedDoc);
    }

    @Override
    public Doctor mapToEntity(DoctorDTO doctorDTO) {
        Doctor doctor = modelMapper.map(doctorDTO, Doctor.class);
        return doctor;
    }

    @Override
    public DoctorDTO mapToDto(Doctor doctor) {
        DoctorDTO doctorDTO = modelMapper.map(doctor, DoctorDTO.class);
        return doctorDTO;
    }

    @Override
    public DoctorDTO UpdateDocDetails(String id, DoctorDTO doctorDTO) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Doctor not exist with id" + id));

        doctor.setDocId(doctorDTO.getDocId());
        doctor.setDoctorName(doctorDTO.getDoctorName());
        doctor.setExperience(doctor.getExperience());
        doctor.setQualification(doctor.getQualification());
        doctor.setSpecialization(doctor.getSpecialization());
        doctor.setDescription(doctor.getDescription());
        doctor.setHospital(doctor.getHospital());
        Doctor doctor1 = doctorRepository.save(doctor);
        return mapToDto(doctor1);
    }

    @Override
    public void DeleteDoctorDetails(String id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Doctor not exist with id" + id));
        doctorRepository.deleteById(id);
    }

    @Override
    public DoctorDTO GetDoctorDetails(String id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Doctor not exist with id" + id));
       return mapToDto(doctor);
    }


    @Override
    public DocDetailsResponse getAllDocList(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        // create Pageable instance
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);

        Page<Doctor> posts = doctorRepository.findAll(pageable);

        // get content for page object
        List<Doctor> listOfPosts = posts.getContent();

        List<DoctorDTO> content= listOfPosts.stream().map(post -> mapToDto(post)).collect(Collectors.toList());

        DocDetailsResponse docDetailsResponse = new DocDetailsResponse();
        docDetailsResponse.setContent(content);
        docDetailsResponse.setPageNo(posts.getNumber());
        docDetailsResponse.setPageSize(posts.getSize());
        docDetailsResponse.setTotalElements(posts.getTotalElements());
        docDetailsResponse.setTotalPages(posts.getTotalPages());
        docDetailsResponse.setLast(posts.isLast());
        return docDetailsResponse;
    }



    @Override
    public List<DoctorDTO> searchByNameOrSpecializationOrHospital(String search) {
        List<Doctor> docFound =doctorRepository.searchByNameOrSpecializationOrHospital(search);
        List<DoctorDTO> collect = docFound.stream().map((doc) -> mapToDto(doc)).collect(Collectors.toList());
        return collect;
    }


}
