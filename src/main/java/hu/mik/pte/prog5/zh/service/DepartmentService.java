package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.DepartmentDTO;
import hu.mik.pte.prog5.zh.dto.SaveDepartmentDTO;
import hu.mik.pte.prog5.zh.entity.Department;
import hu.mik.pte.prog5.zh.mapper.DepartmentMapper;
import hu.mik.pte.prog5.zh.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    public List<DepartmentDTO> listAll() {
        return departmentRepository.findAll().stream().map(departmentMapper::toDto).toList();
    }

    public DepartmentDTO load(Long id) {
        Department d = departmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Department not found"));
        return departmentMapper.toDto(d);
    }

    public DepartmentDTO create(SaveDepartmentDTO dto) {
        if (departmentRepository.existsByCode(dto.getCode())) {
            throw new RuntimeException("Department code already exists");
        }
        Department entity = departmentMapper.fromSaveDto(dto);
        return departmentMapper.toDto(departmentRepository.save(entity));
    }

    public DepartmentDTO update(Long id, SaveDepartmentDTO dto) {
        Department d = departmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Department not found"));
        departmentMapper.updateEntityFromDto(dto, d);
        return departmentMapper.toDto(departmentRepository.save(d));
    }

    public void delete(Long id) {
        Department d = departmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Department not found"));
        departmentRepository.delete(d);
    }
}
