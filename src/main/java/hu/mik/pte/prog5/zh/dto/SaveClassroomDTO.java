package hu.mik.pte.prog5.zh.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SaveClassroomDTO {
    private Long id;

    @NotBlank
    private String code;

    private String building;
    private Integer capacity;
}
