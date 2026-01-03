package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.ClassroomDTO;
import hu.mik.pte.prog5.zh.dto.SaveClassroomDTO;
import hu.mik.pte.prog5.zh.entity.Classroom;
import hu.mik.pte.prog5.zh.mapper.ClassroomMapper;
import hu.mik.pte.prog5.zh.repository.ClassroomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClassroomService {

    private final ClassroomRepository classroomRepository;
    private final ClassroomMapper classroomMapper;

    public List<ClassroomDTO> listAll() {
        return classroomRepository.findAll().stream().map(classroomMapper::toDto).toList();
    }

    public ClassroomDTO load(Long id) {
        Classroom c = classroomRepository.findById(id).orElseThrow(() -> new RuntimeException("Classroom not found"));
        return classroomMapper.toDto(c);
    }

    public ClassroomDTO create(SaveClassroomDTO dto) {
        if (classroomRepository.existsByCode(dto.getCode())) {
            throw new RuntimeException("Classroom code already exists");
        }
        Classroom entity = classroomMapper.fromSaveDto(dto);
        return classroomMapper.toDto(classroomRepository.save(entity));
    }

    public ClassroomDTO update(Long id, SaveClassroomDTO dto) {
        Classroom c = classroomRepository.findById(id).orElseThrow(() -> new RuntimeException("Classroom not found"));
        classroomMapper.updateEntityFromDto(dto, c);
        return classroomMapper.toDto(classroomRepository.save(c));
    }

    public void delete(Long id) {
        Classroom c = classroomRepository.findById(id).orElseThrow(() -> new RuntimeException("Classroom not found"));
        classroomRepository.delete(c);
    }
}
