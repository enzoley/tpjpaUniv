package domain;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.List;

@Entity
public class Quiz extends Kahoot implements Serializable {

    @ManyToMany(cascade = CascadeType.PERSIST)
    private List<QR> qrs;

    public Quiz(User owner, List<QR> qrs) {
        super(owner);
        this.qrs = qrs;
    }
    public Quiz() {
        super();
    }

    public List<QR> getQrs() {
        return qrs;
    }

    public void setQrs(List<QR> qrs) {
        this.qrs = qrs;
    }

}
