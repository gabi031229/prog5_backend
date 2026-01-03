package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.LessonDTO;
import hu.mik.pte.prog5.zh.dto.SaveLessonDTO;
import hu.mik.pte.prog5.zh.service.LessonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/lessons")
@Tag(name = "Lessons", description = "Órák / alkalmak")
public class LessonController {

    private final LessonService lessonService;

    @GetMapping
    @Operation(summary = "órák listázása")
    public List<LessonDTO> listAll() {
        return lessonService.listAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "óra betöltése")
    public LessonDTO load(@PathVariable Long id) {
        return lessonService.load(id);
    }

    @GetMapping("/by-course/{courseId}")
    @Operation(summary = "órák listázása kurzus szerint")
    public List<LessonDTO> listByCourse(@PathVariable Long courseId) {
        return lessonService.listByCourse(courseId);
    }

    @PostMapping
    @Operation(summary = "óra létrehozása")
    public LessonDTO create(@Valid @RequestBody SaveLessonDTO dto) {
        return lessonService.create(dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "óra törlése")
    public void delete(@PathVariable Long id) {
        lessonService.delete(id);
    }
}
