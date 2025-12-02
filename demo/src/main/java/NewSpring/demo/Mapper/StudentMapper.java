package NewSpring.demo.Mapper;
import NewSpring.demo.Dto.StudentDto;
import NewSpring.demo.model.StudentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(target = "firstNameDto",  source ="firstNameEntity")
    @Mapping(target = "lastNameDto", source = "lastNameEntity")
    @Mapping(target = "ageDto", source = "ageEntity")
    @Mapping(target = "facultyDto", source = "facultyEntity")
    StudentDto toDto(StudentEntity studentEntity);

    @Mapping(target = "firstNameEntity",  source ="firstNameDto")
    @Mapping(target = "lastNameEntity", source = "lastNameDto")
    @Mapping(target = "ageEntity", source = "ageDto")
    @Mapping(target = "facultyEntity", source = "facultyDto")
    StudentEntity toEntity(StudentDto studentDto);

    List<StudentDto> toDtoList(List<StudentEntity> studentEntityList);
}
