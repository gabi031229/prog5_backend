package hu.mik.pte.prog5.zh.dto;

import hu.mik.pte.prog5.zh.entity.AttendanceStatus;
import lombok.Data;

@Data
public class AttendanceDTO {
    private Long id;

    private Long studentId;
    private String studentName;

    private Long lessonId;

    private AttendanceStatus status;
    private String note;
}
