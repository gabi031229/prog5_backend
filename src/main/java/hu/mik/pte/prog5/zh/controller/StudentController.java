package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/students")
@Tag(name = "Students", description = "Hallgatók kezelésére szolgál")
public class StudentController {

    private final StudentService studentService;

    @GetMapping
    @Operation(
            summary = "hallgatók listázása"
    )
    public List<StudentDTO> listAllStudents() {
        return this.studentService.listAllStudents();
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "egy hallgató betöltése"
    )
    public StudentDTO loadStudent(@PathVariable Long id) {
        return this.studentService.loadStudent(id);
    }

    @PostMapping
    @Operation(
            summary = "hallgató felvétele a rendszerbe"
    )
    public StudentDTO createStudent(@RequestBody SaveStudentDTO dto) {
        return this.studentService.createStudent(dto);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "hallgató szerkesztése"
    )
    public StudentDTO editStudent(@PathVariable Long id, @RequestBody SaveStudentDTO dto) {
        return this.studentService.updateStudent(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "hallgató törlése"
    )
    public void deleteStudent(@PathVariable Long id) {
        this.studentService.deleteStudent(id);
    }
}
