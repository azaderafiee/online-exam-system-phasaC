package net.rafiee.onlineexam.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;


@Entity
@Table(name = "student_answers", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"student_exam_id", "exam_question_id"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentAnswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_exam_id", nullable = false)
    private StudentExam studentExam;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_question_id", nullable = false)
    private ExamQuestion examQuestion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "selected_option_id")
    private QuestionOption selectedOption;

    @Column(columnDefinition = "TEXT")
    private String textAnswer;

    @Column
    private Boolean isCorrect;

    @Column
    private Double score;


    @Column(nullable = false)
    @Builder.Default
    private Boolean isGraded = false;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;


    public void calculateScoreForMultipleChoice() {
        if (selectedOption != null && examQuestion != null) {
            this.isCorrect = selectedOption.getIsCorrect();
            this.score = isCorrect ? examQuestion.getScore() : 0.0;
            this.isGraded = true;
        }
    }


    public void setManualScore(Double score) {
        if (score < 0 || score > examQuestion.getScore()) {
            throw new IllegalArgumentException("نمره باید بین 0 تا " + examQuestion.getScore() + " باشد");
        }
        this.score = score;
        this.isGraded = true;
    }
}