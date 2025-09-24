package dto;

import domain.TypeU;
import lombok.Data;

@Data
public class UserUpdateDto {
    private String name;
    private String password;
}