package hu.mik.pte.prog5.zh.dto;

import hu.mik.pte.prog5.zh.entity.AttendanceStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SaveAttendanceDTO {

    @NotNull
    private Long studentId;

    @NotNull
    private Long lessonId;

    @NotNull
    private AttendanceStatus status;

    private String note;
}
