package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.DepartmentDTO;
import hu.mik.pte.prog5.zh.dto.SaveDepartmentDTO;
import hu.mik.pte.prog5.zh.service.DepartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/departments")
@Tag(name = "Departments", description = "Tanszékek / intézetek")
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    @Operation(summary = "tanszékek listázása")
    public List<DepartmentDTO> listAll() {
        return departmentService.listAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "tanszék betöltése")
    public DepartmentDTO load(@PathVariable Long id) {
        return departmentService.load(id);
    }

    @PostMapping
    @Operation(summary = "tanszék létrehozása")
    public DepartmentDTO create(@Valid @RequestBody SaveDepartmentDTO dto) {
        return departmentService.create(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "tanszék módosítása")
    public DepartmentDTO update(@PathVariable Long id, @Valid @RequestBody SaveDepartmentDTO dto) {
        return departmentService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "tanszék törlése")
    public void delete(@PathVariable Long id) {
        departmentService.delete(id);
    }
}
