package hu.mik.pte.prog5.zh.mapper;

import hu.mik.pte.prog5.zh.dto.SaveTeacherDTO;
import hu.mik.pte.prog5.zh.dto.TeacherDTO;
import hu.mik.pte.prog5.zh.entity.Teacher;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    @Mapping(target = "departmentId", source = "department.id")
    @Mapping(target = "departmentCode", source = "department.code")
    @Mapping(target = "departmentName", source = "department.name")
    TeacherDTO toDto(Teacher teacher);

    Teacher fromSaveDto(SaveTeacherDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(SaveTeacherDTO dto, @MappingTarget Teacher teacher);
}
