package NewSpring.demo.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "first_name", nullable = false)
    private String firstNameEntity;
    @Column(name = "last_name", nullable = false)
    private String lastNameEntity;
    @Column(name = "age", nullable = false)
    private int ageEntity;
    @Column(name = "faculty", nullable = false)
    private String facultyEntity;
//
//    @ManyToOne
//    @JoinColumn(name = "group_id")
//    private GroupEntity groupEntity;

}
