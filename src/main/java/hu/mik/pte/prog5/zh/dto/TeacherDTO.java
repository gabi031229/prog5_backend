package hu.mik.pte.prog5.zh.dto;

import lombok.Data;

@Data
public class TeacherDTO {
    private Long id;
    private String name;
    private String email;
    private String office;

    private Long departmentId;
    private String departmentCode;
    private String departmentName;
}
