package dto;

import domain.TypeU;

public class UserDTO {
    private Long id;
    private String name;
    private TypeU type;

    public UserDTO() {}

    public UserDTO(Long id, String name, TypeU type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public TypeU getType() {
        return type;
    }

    public void setType(TypeU type) {
        this.type = type;
    }
}

