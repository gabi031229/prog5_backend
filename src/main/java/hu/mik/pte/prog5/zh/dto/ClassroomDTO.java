package hu.mik.pte.prog5.zh.dto;

import lombok.Data;

@Data
public class ClassroomDTO {
    private Long id;
    private String code;
    private String building;
    private Integer capacity;
}
