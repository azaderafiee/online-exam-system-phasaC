package net.rafiee.onlineexam.repository;

import net.rafiee.onlineexam.entity.ExamQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExamQuestionRepository extends JpaRepository<ExamQuestion, Long> {
    
    List<ExamQuestion> findByExamIdOrderByOrderNumberAsc(Long examId);
    
    Optional<ExamQuestion> findByExamIdAndQuestionId(Long examId, Long questionId);
    
    boolean existsByExamIdAndQuestionId(Long examId, Long questionId);
    
    Long countByExamId(Long examId);
    
    @Query("SELECT COALESCE(SUM(eq.score), 0) FROM ExamQuestion eq WHERE eq.exam.id = :examId")
    Double calculateTotalScore(@Param("examId") Long examId);
    
    void deleteByExamId(Long examId);
    
    @Query("SELECT COALESCE(MAX(eq.orderNumber), 0) FROM ExamQuestion eq WHERE eq.exam.id = :examId")
    Optional<Integer> findMaxOrderNumberByExamId(@Param("examId") Long examId);
}