package hu.mik.pte.prog5.zh.mapper;

import hu.mik.pte.prog5.zh.dto.ClassroomDTO;
import hu.mik.pte.prog5.zh.dto.SaveClassroomDTO;
import hu.mik.pte.prog5.zh.entity.Classroom;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ClassroomMapper {

    ClassroomDTO toDto(Classroom entity);

    Classroom fromSaveDto(SaveClassroomDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(SaveClassroomDTO dto, @MappingTarget Classroom entity);
}
