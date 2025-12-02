package NewSpring.demo.Service;


import NewSpring.demo.Dto.GroupDto;
import NewSpring.demo.model.GroupEntity;

import java.util.List;

public interface GroupService {
    GroupDto getGroupById(Long id);
    List<GroupDto> getAllGroups();
    GroupEntity createGroup(GroupDto groupDto);
    void deleteGroupById(Long id);
}
