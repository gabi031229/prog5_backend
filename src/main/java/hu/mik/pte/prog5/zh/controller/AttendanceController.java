package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.AttendanceDTO;
import hu.mik.pte.prog5.zh.dto.SaveAttendanceDTO;
import hu.mik.pte.prog5.zh.service.AttendanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/attendances")
@Tag(name = "Attendances", description = "Jelenlétek")
public class AttendanceController {

    private final AttendanceService attendanceService;

    @GetMapping
    @Operation(summary = "jelenlétek listázása")
    public List<AttendanceDTO> listAll() {
        return attendanceService.listAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "jelenlét betöltése")
    public AttendanceDTO load(@PathVariable Long id) {
        return attendanceService.load(id);
    }

    @GetMapping("/by-lesson/{lessonId}")
    @Operation(summary = "jelenlétek listázása óra szerint")
    public List<AttendanceDTO> listByLesson(@PathVariable Long lessonId) {
        return attendanceService.listByLesson(lessonId);
    }

    @GetMapping("/by-student/{studentId}")
    @Operation(summary = "jelenlétek listázása hallgató szerint")
    public List<AttendanceDTO> listByStudent(@PathVariable Long studentId) {
        return attendanceService.listByStudent(studentId);
    }

    @PostMapping
    @Operation(summary = "jelenlét rögzítése (upsert)")
    public AttendanceDTO upsert(@Valid @RequestBody SaveAttendanceDTO dto) {
        return attendanceService.upsert(dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "jelenlét törlése")
    public void delete(@PathVariable Long id) {
        attendanceService.delete(id);
    }
}
