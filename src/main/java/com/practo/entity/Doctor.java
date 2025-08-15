package com.practo.entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.persistence.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "doctorsList")
public class Doctor {

    @Id
    private String docId;
    private String doctorName;
    private String qualification;
    private String specialization;
    private String experience;
    private String description;
    private String hospital;
}
