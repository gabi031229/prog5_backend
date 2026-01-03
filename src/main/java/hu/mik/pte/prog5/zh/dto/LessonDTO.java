package hu.mik.pte.prog5.zh.dto;

import hu.mik.pte.prog5.zh.entity.LessonType;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class LessonDTO {
    private Long id;

    private Long courseId;
    private String courseName;

    private Long teacherId;
    private String teacherName;

    private Long classroomId;
    private String classroomCode;

    private LessonType type;
    private OffsetDateTime startTime;
    private OffsetDateTime endTime;

    private String topic;
}
