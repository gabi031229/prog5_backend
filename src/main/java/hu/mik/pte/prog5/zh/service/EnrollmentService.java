package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.EnrollmentDTO;
import hu.mik.pte.prog5.zh.dto.SaveEnrollmentDTO;
import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Enrollment;
import hu.mik.pte.prog5.zh.entity.Student;
import hu.mik.pte.prog5.zh.mapper.EnrollmentMapper;
import hu.mik.pte.prog5.zh.repository.CourseRepository;
import hu.mik.pte.prog5.zh.repository.EnrollmentRepository;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentMapper enrollmentMapper;

    public List<EnrollmentDTO> listAll() {
        return enrollmentRepository.findAll().stream().map(enrollmentMapper::toDto).toList();
    }

    public EnrollmentDTO load(Long id) {
        Enrollment e = enrollmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Enrollment not found"));
        return enrollmentMapper.toDto(e);
    }

    public EnrollmentDTO create(SaveEnrollmentDTO dto) {
        if (enrollmentRepository.existsByStudent_IdAndCourse_IdAndSemester(dto.getStudentId(), dto.getCourseId(), dto.getSemester())) {
            throw new RuntimeException("Enrollment already exists for this student/course/semester");
        }

        Student s = studentRepository.findById(dto.getStudentId()).orElseThrow(() -> new RuntimeException("Student not found"));
        Course c = courseRepository.findById(dto.getCourseId()).orElseThrow(() -> new RuntimeException("Course not found"));

        Enrollment e = new Enrollment();
        e.setStudent(s);
        e.setCourse(c);
        e.setSemester(dto.getSemester());
        e.setStatus(dto.getStatus());
        e.setGrade(null);

        return enrollmentMapper.toDto(enrollmentRepository.save(e));
    }

    public EnrollmentDTO setGrade(Long id, Integer grade) {
        Enrollment e = enrollmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Enrollment not found"));
        e.setGrade(grade);
        return enrollmentMapper.toDto(enrollmentRepository.save(e));
    }

    public List<EnrollmentDTO> listByStudent(Long studentId) {
        return enrollmentRepository.findByStudent_Id(studentId).stream().map(enrollmentMapper::toDto).toList();
    }

    public List<EnrollmentDTO> listByCourse(Long courseId) {
        return enrollmentRepository.findByCourse_Id(courseId).stream().map(enrollmentMapper::toDto).toList();
    }

    public void delete(Long id) {
        Enrollment e = enrollmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Enrollment not found"));
        enrollmentRepository.delete(e);
    }
}
