package domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @OneToMany(cascade = CascadeType.PERSIST)
    private List<Classement> participants;

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private short pin;

    @ManyToOne(fetch = FetchType.LAZY)
    private Quiz quiz;

    public Session(List<Classement> participants, Quiz quiz) {
        this.participants = participants;
        this.quiz = quiz;
    }

    public Session() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public List<Classement> getParticipants() {
        return participants;
    }

    public void setParticipants(List<Classement> participants) {
        this.participants = participants;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(short pin) {
        this.pin = pin;
    }

    public Quiz getQuiz() {
        return quiz;
    }

    public void setQuiz(Quiz quiz) {
        this.quiz = quiz;
    }
}
