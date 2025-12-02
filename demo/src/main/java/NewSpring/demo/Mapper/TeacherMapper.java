package NewSpring.demo.Mapper;

import NewSpring.demo.Dto.TeacherDto;
import NewSpring.demo.model.TeacherEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TeacherMapper {
    TeacherEntity toEntity(TeacherDto teacherDto);
    TeacherDto toDto(TeacherEntity teacherEntity);
    List<TeacherDto> toDtoList(List<TeacherEntity> teacherEntityList);
}
