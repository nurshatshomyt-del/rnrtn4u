package NewSpring.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Table(name ="teacher")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TeacherEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "full_name", nullable = false)
    private String fullName;
    @Column(name = "name_subject", nullable = false)
    private String nameSubject;

//
//    @ManyToMany(mappedBy = "teacherEntityList")
//    private List<GroupEntity> groupEntityList;


}
