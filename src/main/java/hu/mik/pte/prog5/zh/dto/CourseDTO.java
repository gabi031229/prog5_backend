package hu.mik.pte.prog5.zh.dto;

import lombok.Data;

@Data
public class CourseDTO {
    private Long id;
    private String name;
    private Boolean archived;

    private Long teacherId;
    private String teacherName;

    private Long departmentId;
    private String departmentCode;
    private String departmentName;
}
