package NewSpring.demo.Service;

import NewSpring.demo.Dto.TeacherDto;
import NewSpring.demo.model.TeacherEntity;

import java.util.List;

public interface TeacherService {
    TeacherDto getTeacherById(Long id);
    List<TeacherDto> getAllTeachers();
    TeacherEntity createTeacher(TeacherDto teacherDto);
    void deleteTeacherById(Long id);
}
