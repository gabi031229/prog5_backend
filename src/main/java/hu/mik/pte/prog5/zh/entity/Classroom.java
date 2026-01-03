package hu.mik.pte.prog5.zh.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Classroom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code;

    private String building;

    private Integer capacity;
}
