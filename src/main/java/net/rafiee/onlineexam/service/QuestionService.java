package net.rafiee.onlineexam.service;

import net.rafiee.onlineexam.dto.DescriptiveQuestionDTO;
import net.rafiee.onlineexam.dto.MultipleChoiceQuestionDTO;
import net.rafiee.onlineexam.dto.QuestionResponseDTO;
import net.rafiee.onlineexam.entity.Question;
import net.rafiee.onlineexam.enumuration.QuestionType;

import java.util.List;

public interface QuestionService {
    

    QuestionResponseDTO createMultipleChoiceQuestion(MultipleChoiceQuestionDTO questionDTO, String username);
    
    QuestionResponseDTO createDescriptiveQuestion(DescriptiveQuestionDTO questionDTO, String username);
    

    QuestionResponseDTO getQuestionById(Long id);
    
    List<QuestionResponseDTO> getQuestions();

    List<QuestionResponseDTO> getQuestionsByInstructorIdAndCourseCode(String username, String courseCode);

    List<QuestionResponseDTO> getQuestionsByCourse(Long courseId);

    List<Question> getByCourseId(Long courseId);

    List<QuestionResponseDTO> getQuestionsByCourseAndType(Long courseId, QuestionType type);
    
    List<QuestionResponseDTO> getQuestionsByInstructor( String username, Long courseId);
    
    List<QuestionResponseDTO> searchQuestionsInCourse(Long courseId, String keyword);
    

    QuestionResponseDTO updateMultipleChoiceQuestion(Long id, MultipleChoiceQuestionDTO questionDTO, String username);
    
    QuestionResponseDTO updateDescriptiveQuestion(Long id, DescriptiveQuestionDTO questionDTO, String username);

    void deleteQuestion(Long id, String username);
    

    Long countQuestionsByCourse(Long courseId);
    
    Long countQuestionsByCourseAndType(Long courseId, QuestionType type);
}
