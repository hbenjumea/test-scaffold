package co.com.haba.api;
import co.com.haba.api.dto.CreateUserDTO;
import co.com.haba.api.dto.EditUserDTO;
import co.com.haba.api.dto.UserDTO;
import co.com.haba.api.mapper.UserDTOMapper;
import co.com.haba.usecase.user.UserUseCase;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * API Rest controller.
 * 
 * Example of how to declare and use a use case:
 * <pre>
 * private final MyUseCase useCase;
 * 
 * public String commandName() {
 *     return useCase.execute();
 * }
 * </pre>
 */
@RestController
@RequestMapping(value = "/api/user", produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
public class ApiRest {

    private final UserUseCase userUseCase;
    private final UserDTOMapper userDTOMapper;
    @PostMapping
    public ResponseEntity<Void> createUser(@RequestBody CreateUserDTO createUserDTO){
        userUseCase.saveUser(userDTOMapper.toModel(createUserDTO));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers(){
        return ResponseEntity.ok(userDTOMapper.toResponseList(userUseCase.getAllUsers()));
    }

    @GetMapping(path = "/{idNumber}")
    public ResponseEntity<UserDTO> getByIdNumber(@PathVariable(name = "idNumber") Long idNumber){
        return ResponseEntity.ok(userDTOMapper.toResponse(userUseCase.getUserByIdNumber(idNumber)));
    }

    @PutMapping
    public ResponseEntity<UserDTO> editUser(@RequestBody EditUserDTO editUserDTO){
        return ResponseEntity.ok(userDTOMapper.toResponse(userUseCase.editUser(userDTOMapper.toModel(editUserDTO))));
    }

    @DeleteMapping(path = "/{idNumber}")
    public ResponseEntity<Void> deleteUser(@PathVariable(name = "idNumber") Long idNumber){
        userUseCase.deleteUser(idNumber);
        return ResponseEntity.ok().build();
    }

}
