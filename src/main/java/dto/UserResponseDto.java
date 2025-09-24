package dto;

import domain.TypeU;
import lombok.Data;

@Data
public class UserResponseDto {
    private Long id;
    private String name;
    private TypeU type;
}

