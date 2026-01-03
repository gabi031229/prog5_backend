package hu.mik.pte.prog5.zh.mapper;

import hu.mik.pte.prog5.zh.dto.EnrollmentDTO;
import hu.mik.pte.prog5.zh.entity.Enrollment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EnrollmentMapper {

    @Mapping(target = "studentId", source = "student.id")
    @Mapping(target = "studentName", source = "student.name")
    @Mapping(target = "courseId", source = "course.id")
    @Mapping(target = "courseName", source = "course.name")
    EnrollmentDTO toDto(Enrollment enrollment);
}
