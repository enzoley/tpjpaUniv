package dto;

import java.util.List;

public class QRDTO {
    private String question;
    private List<String> answers;
    private String correctAnswerIndex;

    public QRDTO() {}

    public QRDTO(String question, List<String> answers, String correctAnswerIndex) {
        this.question = question;
        this.answers = answers;
        this.correctAnswerIndex = correctAnswerIndex;
    }

    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }

    public List<String> getAnswers() { return answers; }
    public void setAnswers(List<String> answers) { this.answers = answers; }

    public String getCorrectAnswerIndex() { return correctAnswerIndex; }
    public void setCorrectAnswerIndex(String correctAnswerIndex) { this.correctAnswerIndex = correctAnswerIndex; }
}