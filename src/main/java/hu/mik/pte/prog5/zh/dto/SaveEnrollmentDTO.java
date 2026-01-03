package hu.mik.pte.prog5.zh.dto;

import hu.mik.pte.prog5.zh.entity.EnrollmentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SaveEnrollmentDTO {

    @NotNull
    private Long studentId;

    @NotNull
    private Long courseId;

    @NotBlank
    private String semester;

    @NotNull
    private EnrollmentStatus status;
}
