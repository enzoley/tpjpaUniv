package dto;

import domain.TypeU;

public class UserDTO {
    private String id;
    private String name;
    private String type;

    public UserDTO() {}

    public UserDTO(String id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(TypeU type) {
        this.type = type.toString();
    }
}

