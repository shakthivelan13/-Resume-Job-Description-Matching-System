package com.example.resumeScore.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Data
public class JobDescription {
    @Id
    private Integer id;

    private String title;

    private List<String> skills;

    private double Experience;


}
