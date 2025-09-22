package dto;

import java.util.List;

public class QuizCreateDTO {
    private Long ownerId;
    private List<QRDTO> qrs;

    public QuizCreateDTO() {}

    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }

    public List<QRDTO> getQrs() { return qrs; }
    public void setQrs(List<QRDTO> qrs) { this.qrs = qrs; }
}