package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.SaveTeacherDTO;
import hu.mik.pte.prog5.zh.dto.TeacherDTO;
import hu.mik.pte.prog5.zh.service.TeacherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/teachers")
@Tag(name = "Teachers", description = "Oktatók kezelésére szolgál")
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping
    @Operation(summary = "oktatók listázása")
    public List<TeacherDTO> listAll() {
        return teacherService.listAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "egy oktató betöltése")
    public TeacherDTO load(@PathVariable Long id) {
        return teacherService.load(id);
    }

    @PostMapping
    @Operation(summary = "oktató létrehozása")
    public TeacherDTO create(@RequestBody SaveTeacherDTO dto) {
        return teacherService.create(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "oktató szerkesztése")
    public TeacherDTO update(@PathVariable Long id, @RequestBody SaveTeacherDTO dto) {
        return teacherService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "oktató törlése")
    public void delete(@PathVariable Long id) {
        teacherService.delete(id);
    }
}
