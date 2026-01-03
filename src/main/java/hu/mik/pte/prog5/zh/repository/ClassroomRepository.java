package hu.mik.pte.prog5.zh.repository;

import hu.mik.pte.prog5.zh.entity.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassroomRepository extends JpaRepository<Classroom, Long> {
    boolean existsByCode(String code);
}
