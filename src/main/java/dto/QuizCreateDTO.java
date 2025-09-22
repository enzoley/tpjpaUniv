package dto;

import java.util.List;

public class QuizCreateDTO {
    private String ownerId;
    private List<QRDTO> qrs;

    public QuizCreateDTO() {}

    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }

    public List<QRDTO> getQrs() { return qrs; }
    public void setQrs(List<QRDTO> qrs) { this.qrs = qrs; }
}