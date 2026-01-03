package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.entity.Student;
import hu.mik.pte.prog5.zh.mapper.StudentMapper;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public List<StudentDTO> listAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toDto)
                .toList();
    }

    public StudentDTO loadStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return studentMapper.toDto(student);
    }

    public StudentDTO createStudent(SaveStudentDTO dto) {
        Student student = studentMapper.fromSaveDto(dto);
        Student saved = studentRepository.save(student);
        return studentMapper.toDto(saved);
    }

    public StudentDTO updateStudent(Long id, SaveStudentDTO dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        studentMapper.updateEntityFromDto(dto, student);

        Student saved = studentRepository.save(student);
        return studentMapper.toDto(saved);
    }

    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        studentRepository.delete(student);
    }
}
