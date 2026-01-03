package hu.mik.pte.prog5.zh.mapper;

import hu.mik.pte.prog5.zh.dto.DepartmentDTO;
import hu.mik.pte.prog5.zh.dto.SaveDepartmentDTO;
import hu.mik.pte.prog5.zh.entity.Department;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {

    DepartmentDTO toDto(Department entity);

    Department fromSaveDto(SaveDepartmentDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(SaveDepartmentDTO dto, @MappingTarget Department entity);
}
