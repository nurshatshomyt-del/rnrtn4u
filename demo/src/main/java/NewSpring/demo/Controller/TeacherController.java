package NewSpring.demo.Controller;

import NewSpring.demo.Dto.TeacherDto;
import NewSpring.demo.Service.impl.TeacherServiceImpl;
import NewSpring.demo.model.TeacherEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherServiceImpl teacherServiceImpl;
    @GetMapping("/{id}")
    public TeacherDto getById(@PathVariable Long id){
        return teacherServiceImpl.getTeacherById(id);
    }
    @GetMapping
    public List<TeacherDto> getAll(){
        return teacherServiceImpl.getAllTeachers();
    }
    @PostMapping
    public TeacherEntity create(@RequestBody TeacherDto teacherDto){
        return teacherServiceImpl.createTeacher(teacherDto);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        teacherServiceImpl.deleteTeacherById(id);
    }

}
