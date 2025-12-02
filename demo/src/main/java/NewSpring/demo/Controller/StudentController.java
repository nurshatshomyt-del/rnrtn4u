package NewSpring.demo.Controller;

import NewSpring.demo.Dto.StudentDto;
import NewSpring.demo.Service.impl.StudentServiceImpl;
import NewSpring.demo.model.StudentEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/students")
public class StudentController {

    private final StudentServiceImpl studentServiceImpl;

    @GetMapping("/{id}")
    public StudentDto getById(@PathVariable Long id){
        return studentServiceImpl.getStudentById(id);
    }
    @GetMapping
    public List<StudentDto> getAll(){
        return studentServiceImpl.getAllStudents();
    }
    @PostMapping
    public StudentEntity create(@RequestBody StudentDto studentDto){
        return studentServiceImpl.createStudent(studentDto);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
         studentServiceImpl.deleteStudentById(id);
    }
}
