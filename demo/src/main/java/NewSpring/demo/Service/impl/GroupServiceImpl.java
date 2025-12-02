package NewSpring.demo.Service.impl;

import NewSpring.demo.Dto.GroupDto;
import NewSpring.demo.Mapper.GroupMapper;
import NewSpring.demo.Repository.GroupRepository;
import NewSpring.demo.Service.GroupService;
import NewSpring.demo.model.GroupEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {
    private final GroupRepository groupRepository;
    private final GroupMapper groupMapper;

    public GroupDto getGroupById(Long id){
        return groupMapper.toDto(groupRepository.findById(id).orElse(null));
    }
    public List<GroupDto> getAllGroups(){
        return groupMapper.toDtoList(groupRepository.findAll());
    }
    public GroupEntity createGroup(GroupDto groupDto){
        return groupRepository.save(groupMapper.toEntity(groupDto));
    };
    public void deleteGroupById(Long id){
        groupRepository.deleteById(id);
    };
}
