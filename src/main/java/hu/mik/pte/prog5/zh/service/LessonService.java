package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.LessonDTO;
import hu.mik.pte.prog5.zh.dto.SaveLessonDTO;
import hu.mik.pte.prog5.zh.entity.Classroom;
import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Lesson;
import hu.mik.pte.prog5.zh.entity.Teacher;
import hu.mik.pte.prog5.zh.mapper.LessonMapper;
import hu.mik.pte.prog5.zh.repository.ClassroomRepository;
import hu.mik.pte.prog5.zh.repository.CourseRepository;
import hu.mik.pte.prog5.zh.repository.LessonRepository;
import hu.mik.pte.prog5.zh.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonService {

    private final LessonRepository lessonRepository;
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final ClassroomRepository classroomRepository;
    private final LessonMapper lessonMapper;

    public List<LessonDTO> listAll() {
        return lessonRepository.findAll().stream().map(lessonMapper::toDto).toList();
    }

    public List<LessonDTO> listByCourse(Long courseId) {
        return lessonRepository.findByCourse_Id(courseId).stream().map(lessonMapper::toDto).toList();
    }

    public LessonDTO load(Long id) {
        Lesson l = lessonRepository.findById(id).orElseThrow(() -> new RuntimeException("Lesson not found"));
        return lessonMapper.toDto(l);
    }

    public LessonDTO create(SaveLessonDTO dto) {
        if (dto.getEndTime().isBefore(dto.getStartTime()) || dto.getEndTime().isEqual(dto.getStartTime())) {
            throw new RuntimeException("endTime must be after startTime");
        }

        Course course = courseRepository.findById(dto.getCourseId()).orElseThrow(() -> new RuntimeException("Course not found"));

        Lesson lesson = new Lesson();
        lesson.setCourse(course);
        lesson.setType(dto.getType());
        lesson.setStartTime(dto.getStartTime());
        lesson.setEndTime(dto.getEndTime());
        lesson.setTopic(dto.getTopic());

        if (dto.getTeacherId() != null) {
            Teacher teacher = teacherRepository.findById(dto.getTeacherId()).orElseThrow(() -> new RuntimeException("Teacher not found"));
            lesson.setTeacher(teacher);
        } else {
            lesson.setTeacher(null);
        }

        if (dto.getClassroomId() != null) {
            Classroom classroom = classroomRepository.findById(dto.getClassroomId()).orElseThrow(() -> new RuntimeException("Classroom not found"));
            lesson.setClassroom(classroom);
        } else {
            lesson.setClassroom(null);
        }

        return lessonMapper.toDto(lessonRepository.save(lesson));
    }

    public void delete(Long id) {
        Lesson l = lessonRepository.findById(id).orElseThrow(() -> new RuntimeException("Lesson not found"));
        lessonRepository.delete(l);
    }
}
