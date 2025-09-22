package dto;

public class KahootDTO {
    private Long id;
    private UserDTO owner;

    public KahootDTO() {}

    public KahootDTO(Long id, UserDTO owner) {
        this.id = id;
        this.owner = owner;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
}