package dto;

import java.util.List;

public class QuizResponseDTO {
    private String id;
    private UserDTO owner;
    private List<QRDTO> qrs;

    public QuizResponseDTO() {}

    public QuizResponseDTO(String id, UserDTO owner, List<QRDTO> qrs) {
        this.id = id;
        this.owner = owner;
        this.qrs = qrs;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public UserDTO getOwner() { return owner; }
    public void setOwner(UserDTO owner) { this.owner = owner; }

    public List<QRDTO> getQrs() { return qrs; }
    public void setQrs(List<QRDTO> qrs) { this.qrs = qrs; }
}