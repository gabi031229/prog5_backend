package hu.mik.pte.prog5.zh.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SaveCourseDTO {
    private Long id;

    @NotBlank
    private String name;

    private Boolean archived;

    private Long teacherId;     // opcionális
    private Long departmentId;  // opcionális
}
