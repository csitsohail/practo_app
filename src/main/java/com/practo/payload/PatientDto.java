package com.practo.payload;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Setter
@Getter

public class PatientDto {
    private String patientId;
    private String name;
    private String disease;
    private int age;
}
