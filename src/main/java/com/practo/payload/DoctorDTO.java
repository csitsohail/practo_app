package com.practo.payload;

import com.practo.entity.Review;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class DoctorDTO {

    private String docId;
    private String doctorName;
    private String qualification;
    private String specialization;
    private String experience;
    private String description;
    private String hospital;
    private List<Review> reviews;
    private double ratingPercentage;

}
