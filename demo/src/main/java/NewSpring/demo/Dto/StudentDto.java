package NewSpring.demo.Dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    private Long id;
    private String firstNameDto;
    private String lastNameDto;
    private int ageDto;
    private String facultyDto;
}
