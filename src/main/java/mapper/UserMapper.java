package mapper;

import domain.User;
import dto.UserResponseDto;
import org.mapstruct.Mapper;

@Mapper
public interface UserMapper {

    UserMapper INSTANCE = org.mapstruct.factory.Mappers.getMapper(UserMapper.class);

    UserResponseDto toDto(User user);
}