package com.practo.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Id;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ReviewDto {

    @Id
    private String reviewId;
    private String doctorId;
    private String patientId;
    private int rating;
}
