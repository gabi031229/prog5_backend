package hu.mik.pte.prog5.zh.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(
        uniqueConstraints = @UniqueConstraint(
                name = "uq_enrollment_student_course_semester",
                columnNames = {"student_id", "course_id", "semester"}
        )
)
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne(optional = false)
    @JoinColumn(name = "course_id")
    private Course course;

    private String semester; // pl. "2025/26/1"

    @Enumerated(EnumType.STRING)
    private EnrollmentStatus status;

    private Integer grade; // pl. 1-5 vagy 0-100, ahogy akarod
}
