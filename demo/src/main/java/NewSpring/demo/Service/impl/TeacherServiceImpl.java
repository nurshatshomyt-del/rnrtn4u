package NewSpring.demo.Service.impl;

import NewSpring.demo.Dto.TeacherDto;
import NewSpring.demo.Mapper.TeacherMapper;
import NewSpring.demo.Repository.TeacherRepository;
import NewSpring.demo.Service.TeacherService;
import NewSpring.demo.model.TeacherEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {
    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    public TeacherDto getTeacherById(Long id){
        return teacherMapper.toDto(teacherRepository.findById(id).orElse(null));
    }
    public List<TeacherDto> getAllTeachers(){
        return teacherMapper.toDtoList(teacherRepository.findAll());
    }
    public TeacherEntity createTeacher(TeacherDto teacherDto){
        return teacherRepository.save(teacherMapper.toEntity(teacherDto));
    }
    public void deleteTeacherById(Long id){
        teacherRepository.deleteById(id);
    };
}
