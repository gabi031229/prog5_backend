package hu.mik.pte.prog5.zh.repository;

import hu.mik.pte.prog5.zh.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    boolean existsByStudent_IdAndCourse_IdAndSemester(Long studentId, Long courseId, String semester);

    List<Enrollment> findByStudent_Id(Long studentId);

    List<Enrollment> findByCourse_Id(Long courseId);
}
