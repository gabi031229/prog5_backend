package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.ClassroomDTO;
import hu.mik.pte.prog5.zh.dto.SaveClassroomDTO;
import hu.mik.pte.prog5.zh.service.ClassroomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/classrooms")
@Tag(name = "Classrooms", description = "Termek")
public class ClassroomController {

    private final ClassroomService classroomService;

    @GetMapping
    @Operation(summary = "termek listázása")
    public List<ClassroomDTO> listAll() {
        return classroomService.listAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "terem betöltése")
    public ClassroomDTO load(@PathVariable Long id) {
        return classroomService.load(id);
    }

    @PostMapping
    @Operation(summary = "terem létrehozása")
    public ClassroomDTO create(@Valid @RequestBody SaveClassroomDTO dto) {
        return classroomService.create(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "terem módosítása")
    public ClassroomDTO update(@PathVariable Long id, @Valid @RequestBody SaveClassroomDTO dto) {
        return classroomService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "terem törlése")
    public void delete(@PathVariable Long id) {
        classroomService.delete(id);
    }
}
