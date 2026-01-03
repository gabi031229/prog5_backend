package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.SaveTeacherDTO;
import hu.mik.pte.prog5.zh.dto.TeacherDTO;
import hu.mik.pte.prog5.zh.entity.Department;
import hu.mik.pte.prog5.zh.entity.Teacher;
import hu.mik.pte.prog5.zh.mapper.TeacherMapper;
import hu.mik.pte.prog5.zh.repository.DepartmentRepository;
import hu.mik.pte.prog5.zh.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final DepartmentRepository departmentRepository;
    private final TeacherMapper teacherMapper;

    public List<TeacherDTO> listAll() {
        return teacherRepository.findAll().stream().map(teacherMapper::toDto).toList();
    }

    public TeacherDTO load(Long id) {
        Teacher t = teacherRepository.findById(id).orElseThrow(() -> new RuntimeException("Teacher not found"));
        return teacherMapper.toDto(t);
    }

    public TeacherDTO create(SaveTeacherDTO dto) {
        Teacher entity = teacherMapper.fromSaveDto(dto);
        applyDepartmentFromDto(dto, entity);
        return teacherMapper.toDto(teacherRepository.save(entity));
    }

    public TeacherDTO update(Long id, SaveTeacherDTO dto) {
        Teacher t = teacherRepository.findById(id).orElseThrow(() -> new RuntimeException("Teacher not found"));
        teacherMapper.updateEntityFromDto(dto, t);
        applyDepartmentFromDto(dto, t);
        return teacherMapper.toDto(teacherRepository.save(t));
    }

    public void delete(Long id) {
        Teacher t = teacherRepository.findById(id).orElseThrow(() -> new RuntimeException("Teacher not found"));
        teacherRepository.delete(t);
    }

    private void applyDepartmentFromDto(SaveTeacherDTO dto, Teacher teacher) {
        if (dto.getDepartmentId() == null) {
            teacher.setDepartment(null);
            return;
        }

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        teacher.setDepartment(department);
    }
}
