package dto;

public class KahootDTO {
    private String id;
    private UserDTO owner;

    public KahootDTO() {}

    public KahootDTO(String id, UserDTO owner) {
        this.id = id;
        this.owner = owner;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
}