package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.AttendanceDTO;
import hu.mik.pte.prog5.zh.dto.SaveAttendanceDTO;
import hu.mik.pte.prog5.zh.entity.Attendance;
import hu.mik.pte.prog5.zh.entity.Lesson;
import hu.mik.pte.prog5.zh.entity.Student;
import hu.mik.pte.prog5.zh.mapper.AttendanceMapper;
import hu.mik.pte.prog5.zh.repository.AttendanceRepository;
import hu.mik.pte.prog5.zh.repository.LessonRepository;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;
    private final LessonRepository lessonRepository;
    private final AttendanceMapper attendanceMapper;

    public List<AttendanceDTO> listAll() {
        return attendanceRepository.findAll().stream().map(attendanceMapper::toDto).toList();
    }

    public List<AttendanceDTO> listByLesson(Long lessonId) {
        return attendanceRepository.findByLesson_Id(lessonId).stream().map(attendanceMapper::toDto).toList();
    }

    public List<AttendanceDTO> listByStudent(Long studentId) {
        return attendanceRepository.findByStudent_Id(studentId).stream().map(attendanceMapper::toDto).toList();
    }

    public AttendanceDTO load(Long id) {
        Attendance a = attendanceRepository.findById(id).orElseThrow(() -> new RuntimeException("Attendance not found"));
        return attendanceMapper.toDto(a);
    }

    public AttendanceDTO upsert(SaveAttendanceDTO dto) {
        Attendance attendance = attendanceRepository
                .findByStudent_IdAndLesson_Id(dto.getStudentId(), dto.getLessonId())
                .orElseGet(() -> {
                    Student s = studentRepository.findById(dto.getStudentId()).orElseThrow(() -> new RuntimeException("Student not found"));
                    Lesson l = lessonRepository.findById(dto.getLessonId()).orElseThrow(() -> new RuntimeException("Lesson not found"));

                    Attendance a = new Attendance();
                    a.setStudent(s);
                    a.setLesson(l);
                    return a;
                });

        attendance.setStatus(dto.getStatus());
        attendance.setNote(dto.getNote());

        return attendanceMapper.toDto(attendanceRepository.save(attendance));
    }

    public void delete(Long id) {
        Attendance a = attendanceRepository.findById(id).orElseThrow(() -> new RuntimeException("Attendance not found"));
        attendanceRepository.delete(a);
    }
}
