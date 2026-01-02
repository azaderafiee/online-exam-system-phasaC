package net.rafiee.onlineexam.service;

import net.rafiee.onlineexam.dto.*;

import java.util.List;

public interface ExamQuestionService {
    
    ExamQuestionResponseDTO addQuestionToExam(Long examId, AddQuestionToExamDTO dto, String username);
    
    List<ExamQuestionResponseDTO> addMultipleQuestionsToExam(Long examId, AddMultipleQuestionsToExamDTO dto, String username);
    
    List<ExamQuestionResponseDTO> getExamQuestions(Long examId);
    
    ExamWithQuestionsResponseDTO getExamWithQuestions(Long examId);
    
    ExamQuestionResponseDTO updateQuestionScore(Long examId, Long questionId, UpdateQuestionScoreDTO dto, String username);
    

    void removeQuestionFromExam(Long examId, Long questionId, String username);
    

    void reorderQuestions(Long examId, List<Long> questionIds, String username);
    

    Double calculateExamTotalScore(Long examId);
}