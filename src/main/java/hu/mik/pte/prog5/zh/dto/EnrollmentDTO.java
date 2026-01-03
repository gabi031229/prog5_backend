package hu.mik.pte.prog5.zh.dto;

import hu.mik.pte.prog5.zh.entity.EnrollmentStatus;
import lombok.Data;

@Data
public class EnrollmentDTO {
    private Long id;

    private Long studentId;
    private String studentName;

    private Long courseId;
    private String courseName;

    private String semester;
    private EnrollmentStatus status;
    private Integer grade;
}
