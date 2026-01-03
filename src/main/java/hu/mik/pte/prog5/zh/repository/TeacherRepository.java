package hu.mik.pte.prog5.zh.repository;

import hu.mik.pte.prog5.zh.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}
