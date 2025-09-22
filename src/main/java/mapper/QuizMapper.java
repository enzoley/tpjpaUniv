package mapper;

import domain.QR;
import domain.Quiz;
import domain.User;
import dto.QRDTO;
import dto.QuizCreateDTO;
import dto.QuizResponseDTO;

import java.util.ArrayList;
import java.util.List;

public class QuizMapper {

    private QuizMapper() {}

    // Convertir DTO → Entité
    public static Quiz toEntity(QuizCreateDTO dto, User owner) {
        List<QR> qrs = new ArrayList<>();
        if (dto.getQrs() != null) {
            for (QRDTO qrDTO : dto.getQrs()) {
                QR qr = new QR();
                qr.setQuestion(qrDTO.getQuestion());
                qr.setAnswers(qrDTO.getAnswers());
                qr.setCorrectAnswerIndex(Integer.parseInt(qrDTO.getCorrectAnswerIndex()));
                qrs.add(qr);
            }
        }
        return new Quiz(owner, qrs);
    }

    // Convertir Entité → DTO
    public static QuizResponseDTO toDTO(Quiz quiz) {
        List<QRDTO> qrs = new ArrayList<>();
        if (quiz.getQrs() != null) {
            for (QR qr : quiz.getQrs()) {
                QRDTO qrDTO = new QRDTO(
                        qr.getQuestion(),
                        qr.getAnswers(),
                        String.valueOf(qr.getCorrectAnswerIndex())
                );
                qrs.add(qrDTO);
            }
        }
        return new QuizResponseDTO(
                quiz.getId() != null ? quiz.getId().toString() : null,
                UserMapper.toDTO(quiz.getOwner()),
                qrs
        );
    }
}