package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.EnrollmentDTO;
import hu.mik.pte.prog5.zh.dto.SaveEnrollmentDTO;
import hu.mik.pte.prog5.zh.dto.SetGradeDTO;
import hu.mik.pte.prog5.zh.service.EnrollmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/enrollments")
@Tag(name = "Enrollments", description = "Kurzusfelvételek kezelésére szolgál")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @GetMapping
    @Operation(summary = "felvételek listázása")
    public List<EnrollmentDTO> listAll() {
        return enrollmentService.listAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "egy felvétel betöltése")
    public EnrollmentDTO load(@PathVariable Long id) {
        return enrollmentService.load(id);
    }

    @PostMapping
    @Operation(summary = "kurzus felvétele")
    public EnrollmentDTO create(@RequestBody SaveEnrollmentDTO dto) {
        return enrollmentService.create(dto);
    }

    @PutMapping("/{id}/grade")
    @Operation(summary = "jegy beállítása egy felvételhez")
    public EnrollmentDTO setGrade(@PathVariable Long id, @RequestBody SetGradeDTO dto) {
        return enrollmentService.setGrade(id, dto.getGrade());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "felvétel törlése")
    public void delete(@PathVariable Long id) {
        enrollmentService.delete(id);
    }
}
