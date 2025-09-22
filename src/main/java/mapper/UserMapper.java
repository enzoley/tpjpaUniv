package mapper;

import domain.User;
import dto.UserDTO;

public class UserMapper {

    private UserMapper() {}

    // Conversion User (entité JPA) → UserDTO (API)
    public static UserDTO toDTO(User user) {
        if (user == null) return null;
        return new UserDTO(
                user.getId() != null ? user.getId().toString() : null,
                user.getName(),
                user.getType() != null ? user.getType().name() : null
        );
    }
}
