package NewSpring.demo.Controller;

import NewSpring.demo.Dto.GroupDto;
import NewSpring.demo.Service.impl.GroupServiceImpl;
import NewSpring.demo.model.GroupEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/groups")
public class GroupController {
    private final GroupServiceImpl groupServiceImpl;

    @GetMapping("/{id}")
    public GroupDto getById(@PathVariable Long id){
        return groupServiceImpl.getGroupById(id);
    }

    @GetMapping
    public List<GroupDto> getAll(){
        return groupServiceImpl.getAllGroups();
    }

    @PostMapping
    public GroupEntity create(@RequestBody GroupDto groupDto){
        return groupServiceImpl.createGroup(groupDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        groupServiceImpl.deleteGroupById(id);
    }

}
