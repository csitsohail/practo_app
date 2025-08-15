package com.practo.service;

import com.practo.config.TimeSlotManager;
import com.practo.entity.Booking;
import com.practo.entity.Doctor;
import com.practo.entity.Patient;
import com.practo.exceptionpackage.ResourceNotFound;
import com.practo.payload.BookingDto;
import com.practo.payload.DoctorDTO;
import com.practo.payload.PatientDto;
import com.practo.repository.BookingRepository;
import com.practo.repository.DoctorRepository;
import com.practo.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Service
public class BookingServiceImpl implements BookingService{
    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private DoctorRepository doctorRepository;
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private TimeSlotManager timeSlotManager;
    public void bookAnAppointment(BookingDto bookingDto) {

        DoctorDTO doctorDTO = new DoctorDTO();
        doctorDTO.setDocId(bookingDto.getDoctorId());  // Assuming DoctorDTO has a setter method for docId

        PatientDto patientDto = new PatientDto();
        patientDto.setPatientId(bookingDto.getPatientId());  // Assuming PatientDto has a setter method for patientId

        // Fetching doctor and patient details from repositories based on IDs
        Doctor doctor = doctorRepository.findById(doctorDTO.getDocId())
                .orElseThrow(() -> new ResourceNotFound("Doctor not found with this ID: " + doctorDTO.getDocId()));

        Patient patient = patientRepository.findById(patientDto.getPatientId())
                .orElseThrow(() -> new ResourceNotFound("Patient not found with this ID: " + patientDto.getPatientId()));

        List<String> availableTimeSlots = timeSlotManager.getAvailableTimeSlots();

        Booking booking = new Booking();
        for (String slots : availableTimeSlots) {
            if (slots.equals(bookingDto.getBookingTime())) {
                availableTimeSlots.remove(slots);
            }
        }

        ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);
        executor.scheduleAtFixedRate(() -> {
            availableTimeSlots.add("10:15 AM");
            availableTimeSlots.add("11:15 AM");
            availableTimeSlots.add("12:15 AM");
        }, 0, 24, TimeUnit.HOURS);
        if (doctor.getDocId().equals(bookingDto.getDoctorId()) && patient.getPatientId().equals(bookingDto.getPatientId())) {
            String appointmentId = UUID.randomUUID().toString();
            booking.setAppointmentId(appointmentId);
            booking.setDoctorId(doctorDTO.getDocId());
            booking.setPatientId(patientDto.getPatientId());
            booking.setBookingTime(availableTimeSlots.toString());
            if (booking.getBookingTime() != null) {
                bookingRepository.save(booking);
            } else {
                System.out.println("Time Slot Not Available");
            }
        }else{
            System.out.println("error");
        }
    }

}
