package hu.mik.pte.prog5.zh.mapper;

import hu.mik.pte.prog5.zh.dto.AttendanceDTO;
import hu.mik.pte.prog5.zh.entity.Attendance;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AttendanceMapper {

    @Mapping(target = "studentId", source = "student.id")
    @Mapping(target = "studentName", source = "student.name")
    @Mapping(target = "lessonId", source = "lesson.id")
    AttendanceDTO toDto(Attendance attendance);
}
