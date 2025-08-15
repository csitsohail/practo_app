package com.practo.controller;

import com.practo.payload.BookingDto;
import com.practo.repository.BookingRepository;
import com.practo.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private BookingService bookingService;
    @PostMapping
    public ResponseEntity<String>BookAnAppointment(@RequestBody BookingDto bookingDto){
        bookingService.bookAnAppointment(bookingDto);
        return new ResponseEntity<>("Booking is Confirmed", HttpStatus.CREATED);
    }
}
