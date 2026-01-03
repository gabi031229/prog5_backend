package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Department;
import hu.mik.pte.prog5.zh.entity.Teacher;
import hu.mik.pte.prog5.zh.mapper.CourseMapper;
import hu.mik.pte.prog5.zh.repository.CourseRepository;
import hu.mik.pte.prog5.zh.repository.DepartmentRepository;
import hu.mik.pte.prog5.zh.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final DepartmentRepository departmentRepository;
    private final CourseMapper courseMapper;

    public List<CourseDTO> listAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(courseMapper::toDto)
                .toList();
    }

    public CourseDTO loadCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        return courseMapper.toDto(course);
    }

    public CourseDTO createCourse(SaveCourseDTO dto) {
        Course course = new Course();

        courseMapper.updateEntityFromDto(dto, course);

        if (course.getArchived() == null) {
            course.setArchived(false);
        }

        applyTeacherFromDto(dto, course);
        applyDepartmentFromDto(dto, course);

        Course saved = courseRepository.save(course);
        return courseMapper.toDto(saved);
    }

    public CourseDTO updateCourse(Long id, SaveCourseDTO dto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        courseMapper.updateEntityFromDto(dto, course);

        applyTeacherFromDto(dto, course);
        applyDepartmentFromDto(dto, course);

        Course saved = courseRepository.save(course);
        return courseMapper.toDto(saved);
    }

    public void deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        courseRepository.delete(course);
    }

    private void applyTeacherFromDto(SaveCourseDTO dto, Course course) {
        if (dto.getTeacherId() == null) {
            course.setTeacher(null);
            return;
        }

        Teacher teacher = teacherRepository.findById(dto.getTeacherId())
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        course.setTeacher(teacher);
    }

    private void applyDepartmentFromDto(SaveCourseDTO dto, Course course) {
        if (dto.getDepartmentId() == null) {
            course.setDepartment(null);
            return;
        }

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        course.setDepartment(department);
    }
}
