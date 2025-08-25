package co.com.haba.model.user;
import lombok.*;
//import lombok.NoArgsConstructor;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class User {

    private String name;
    private String lastname;
    private Integer age;
    private Integer idType;
    private Long idNumber;
}
