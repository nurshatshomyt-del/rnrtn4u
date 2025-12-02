package NewSpring.demo.Service.impl;

import NewSpring.demo.Dto.StudentDto;
import NewSpring.demo.Mapper.StudentMapper;
import NewSpring.demo.Repository.StudentRepository;
import NewSpring.demo.Service.StudentService;
import NewSpring.demo.model.StudentEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentDto getStudentById(Long id){
     return studentMapper.toDto(studentRepository.findById(id).orElse(null));
    }
    public List<StudentDto> getAllStudents(){
       return studentMapper.toDtoList(studentRepository.findAll());
    }
    public StudentEntity createStudent(StudentDto studentDto){
        return studentRepository.save(studentMapper.toEntity(studentDto));
    }
    public void deleteStudentById(Long id){
        studentRepository.deleteById(id);
    }
}
