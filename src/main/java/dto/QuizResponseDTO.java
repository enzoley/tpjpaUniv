package dto;

import java.util.List;

public class QuizResponseDTO {
    private Long id;
    private UserDTO owner;
    private List<QRDTO> qrs;

    public QuizResponseDTO() {}

    public QuizResponseDTO(Long id, UserDTO owner, List<QRDTO> qrs) {
        this.id = id;
        this.owner = owner;
        this.qrs = qrs;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public UserDTO getOwner() { return owner; }
    public void setOwner(UserDTO owner) { this.owner = owner; }

    public List<QRDTO> getQrs() { return qrs; }
    public void setQrs(List<QRDTO> qrs) { this.qrs = qrs; }
}