package NewSpring.demo.Service;

import NewSpring.demo.Dto.StudentDto;
import NewSpring.demo.model.StudentEntity;
import org.springframework.stereotype.Service;

import java.util.List;


public interface StudentService {
    StudentDto getStudentById(Long id);
    List<StudentDto> getAllStudents();
    StudentEntity createStudent(StudentDto studentDto);
    void deleteStudentById(Long id);

}
