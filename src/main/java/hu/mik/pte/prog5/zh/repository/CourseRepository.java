package hu.mik.pte.prog5.zh.repository;

import hu.mik.pte.prog5.zh.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
