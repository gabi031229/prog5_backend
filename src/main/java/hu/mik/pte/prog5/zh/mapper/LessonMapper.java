package hu.mik.pte.prog5.zh.mapper;

import hu.mik.pte.prog5.zh.dto.LessonDTO;
import hu.mik.pte.prog5.zh.entity.Lesson;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LessonMapper {

    @Mapping(target = "courseId", source = "course.id")
    @Mapping(target = "courseName", source = "course.name")
    @Mapping(target = "teacherId", source = "teacher.id")
    @Mapping(target = "teacherName", source = "teacher.name")
    @Mapping(target = "classroomId", source = "classroom.id")
    @Mapping(target = "classroomCode", source = "classroom.code")
    LessonDTO toDto(Lesson lesson);
}
