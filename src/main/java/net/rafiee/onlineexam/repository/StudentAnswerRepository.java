package net.rafiee.onlineexam.repository;

import net.rafiee.onlineexam.entity.ExamQuestion;
import net.rafiee.onlineexam.entity.StudentAnswer;
import net.rafiee.onlineexam.entity.StudentExam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentAnswerRepository extends JpaRepository<StudentAnswer, Long> {


    Optional<StudentAnswer> findByStudentExamAndExamQuestion(StudentExam studentExam, ExamQuestion examQuestion);


    List<StudentAnswer> findByStudentExam(StudentExam studentExam);


    List<StudentAnswer> findByStudentExamAndIsGradedFalse(StudentExam studentExam);


    long countByStudentExam(StudentExam studentExam);


    long countByStudentExamAndIsCorrectTrue(StudentExam studentExam);


    @Query("SELECT SUM(sa.score) FROM StudentAnswer sa WHERE sa.studentExam = :studentExam AND sa.isGraded = true")
    Double calculateTotalScore(@Param("studentExam") StudentExam studentExam);


    @Query("SELECT CASE WHEN COUNT(sa) = 0 THEN true ELSE false END FROM StudentAnswer sa WHERE sa.studentExam = :studentExam AND sa.isGraded = false")
    boolean areAllQuestionsGraded(@Param("studentExam") StudentExam studentExam);


    void deleteByStudentExam(StudentExam studentExam);
}