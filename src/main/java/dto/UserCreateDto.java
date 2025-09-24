package dto;

import domain.TypeU;
import lombok.Data;

@Data
public class UserCreateDto {
    private String name;
    private String password;
    private TypeU type;
}