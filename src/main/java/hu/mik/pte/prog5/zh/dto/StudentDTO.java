package hu.mik.pte.prog5.zh.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StudentDTO {
    private Long id;
    @NotBlank
    private String name;
    @Email
    private String email;
}
