package mapper;

import domain.Kahoot;
import dto.KahootDTO;

public class KahootMapper {

    private KahootMapper() {}

    public static KahootDTO toDTO(Kahoot kahoot) {
        if (kahoot == null) return null;
        return new KahootDTO(
                kahoot.getId() != null ? kahoot.getId().toString() : null,
                UserMapper.toDTO(kahoot.getOwner())
        );
    }
}