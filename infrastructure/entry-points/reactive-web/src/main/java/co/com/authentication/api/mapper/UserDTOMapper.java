package co.com.authentication.api.mapper;

import co.com.authentication.api.dto.CreateUserDTO;
import co.com.authentication.api.dto.EditUserDTO;
import co.com.authentication.api.dto.UserDTO;
import co.com.authentication.model.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserDTOMapper {

    UserDTO toDTO(User user);

    List<UserDTO> toDTOList(List<User> users);

    @Mapping(target = "id", ignore = true)
    User toModel(CreateUserDTO createUserDTO);

    User toModel(EditUserDTO editarDTO);
}
