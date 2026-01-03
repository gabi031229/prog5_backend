package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.EnrollmentDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.service.CourseService;
import hu.mik.pte.prog5.zh.service.EnrollmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/courses")
@Tag(name = "Courses", description = "Kurzusok kezelésére szolgál")
public class CourseController {

    private final CourseService courseService;

    // Opcionális: csak akkor kell, ha van Enrollment modulod
    private final EnrollmentService enrollmentService;

    @GetMapping
    @Operation(summary = "kurzusok listázása")
    public List<CourseDTO> listAll() {
        return courseService.listAllCourses();
    }

    @GetMapping("/{id}")
    @Operation(summary = "egy kurzus betöltése")
    public CourseDTO load(@PathVariable Long id) {
        return courseService.loadCourse(id);
    }

    @PostMapping
    @Operation(summary = "kurzus létrehozása")
    public CourseDTO create(@Valid @RequestBody SaveCourseDTO dto) {
        return courseService.createCourse(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "kurzus szerkesztése")
    public CourseDTO update(@PathVariable Long id, @Valid @RequestBody SaveCourseDTO dto) {
        return courseService.updateCourse(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "kurzus törlése")
    public void delete(@PathVariable Long id) {
        courseService.deleteCourse(id);
    }

    /**
     * Opcionális végpont: adott kurzus felvételeinek listázása
     * Csak akkor használd, ha bevezetted az Enrollment entitást/service-t.
     */
    @GetMapping("/{id}/enrollments")
    @Operation(summary = "adott kurzus felvételeinek listázása")
    public List<EnrollmentDTO> listEnrollments(@PathVariable Long id) {
        return enrollmentService.listByCourse(id);
    }
}
