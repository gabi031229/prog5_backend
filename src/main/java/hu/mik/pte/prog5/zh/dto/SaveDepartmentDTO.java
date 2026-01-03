package hu.mik.pte.prog5.zh.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SaveDepartmentDTO {
    private Long id;

    @NotBlank
    private String code;

    @NotBlank
    private String name;
}
