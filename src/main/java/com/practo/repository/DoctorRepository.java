package com.practo.repository;

import com.practo.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor,String> {

    @Query("SELECT d FROM Doctor d WHERE d.doctorName LIKE %:search% OR d.specialization LIKE %:search% OR d.hospital LIKE %:search%")
    List<Doctor> searchByNameOrSpecializationOrHospital(@Param("search") String search);
}
