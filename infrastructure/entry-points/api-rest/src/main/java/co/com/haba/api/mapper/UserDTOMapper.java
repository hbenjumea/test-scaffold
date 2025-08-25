package co.com.haba.api.mapper;

import co.com.haba.api.dto.CreateUserDTO;
import co.com.haba.api.dto.EditUserDTO;
import co.com.haba.api.dto.UserDTO;
import co.com.haba.model.user.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserDTOMapper {

    UserDTO toResponse(User user);
    List<UserDTO> toResponseList(List<User> users);
    User toModel(CreateUserDTO createUserDTO);
    User toModel(EditUserDTO editUserDTO);
}
