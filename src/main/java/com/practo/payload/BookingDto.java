package com.practo.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.persistence.Id;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BookingDto {
     @Id
    private String appointmentId;
    private String patientId;
    private String doctorId;
    private String bookingTime;
    private String message;
}
