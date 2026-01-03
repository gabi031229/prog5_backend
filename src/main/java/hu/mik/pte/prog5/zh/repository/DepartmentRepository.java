package hu.mik.pte.prog5.zh.repository;

import hu.mik.pte.prog5.zh.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
    boolean existsByCode(String code);
}
