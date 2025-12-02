package NewSpring.demo.Mapper;

import NewSpring.demo.Dto.GroupDto;
import NewSpring.demo.model.GroupEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GroupMapper {
    GroupEntity toEntity(GroupDto groupDto);
    GroupDto toDto(GroupEntity groupEntity);
    List<GroupDto> toDtoList(List<GroupEntity> groupEntityList);
}
