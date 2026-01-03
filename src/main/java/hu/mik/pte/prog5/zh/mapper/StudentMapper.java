package hu.mik.pte.prog5.zh.mapper;

import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    StudentDTO toDto(Student student);

    Student toEntity(StudentDTO dto);

    Student fromSaveDto(SaveStudentDTO dto);

    void updateEntityFromDto(SaveStudentDTO dto, @MappingTarget Student student);
}
