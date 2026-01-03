package hu.mik.pte.prog5.zh.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SetGradeDTO {
    @NotNull
    private Integer grade;
}
