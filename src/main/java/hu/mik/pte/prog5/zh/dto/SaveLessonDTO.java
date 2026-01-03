package hu.mik.pte.prog5.zh.dto;

import hu.mik.pte.prog5.zh.entity.LessonType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class SaveLessonDTO {

    @NotNull
    private Long courseId;

    private Long teacherId;
    private Long classroomId;

    @NotNull
    private LessonType type;

    @NotNull
    private OffsetDateTime startTime;

    @NotNull
    private OffsetDateTime endTime;

    private String topic;
}
