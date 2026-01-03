package hu.mik.pte.prog5.zh.repository;

import hu.mik.pte.prog5.zh.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    boolean existsByStudent_IdAndLesson_Id(Long studentId, Long lessonId);

    Optional<Attendance> findByStudent_IdAndLesson_Id(Long studentId, Long lessonId);

    List<Attendance> findByLesson_Id(Long lessonId);

    List<Attendance> findByStudent_Id(Long studentId);
}
