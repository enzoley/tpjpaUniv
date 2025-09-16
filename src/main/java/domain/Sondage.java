package domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Entity
public class Sondage extends Kahoot {

    @ElementCollection
    private List<String> questions;

    @ElementCollection
    private List<ArrayList<String>> answers;

    @ManyToMany
    private List<User> participants;

    public Sondage(User owner, List<String> questions, List<ArrayList<String>> answers, List<User> participants) {
        super(owner);
        this.questions = questions;
        this.answers = answers;
        this.participants = participants;
    }

    public Sondage() {
        super();
    }

    public List<String> getQuestions() {
        return questions;
    }

    public void setQuestions(List<String> questions) {
        this.questions = questions;
    }

    public List<ArrayList<String>> getAnswers() {
        return answers;
    }

    public void setAnswers(List<ArrayList<String>> answers) {
        this.answers = answers;
    }

    public List<User> getParticipants() {
        return participants;
    }

    public void setParticipants(List<User> participants) {
        this.participants = participants;
    }
}
