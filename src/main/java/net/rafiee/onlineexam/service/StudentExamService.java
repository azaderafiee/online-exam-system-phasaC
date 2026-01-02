package net.rafiee.onlineexam.service;

import net.rafiee.onlineexam.dto.*;

import java.util.List;


public interface StudentExamService {


    List<CourseResponseDTO> getStudentCourses(Long studentId);


    List<ExamForStudentDTO> getCourseExamsForStudent(Long studentId, Long courseId);


    StartExamResponseDTO startExam(Long studentId, Long examId);


    StartExamResponseDTO getExamProgress(Long studentId, Long studentExamId);


    void submitAnswer(Long studentId, Long studentExamId, SubmitAnswerDTO answerDTO);


    void submitMultipleAnswers(Long studentId, Long studentExamId, List<SubmitAnswerDTO> answers);


    ExamResultDTO completeExam(Long studentId, Long studentExamId);


    ExamResultDTO getExamResult(Long studentId, Long studentExamId);


    boolean canStudentParticipate(Long studentId, Long examId);


    List<ExamResultDTO> getCompletedExams(Long studentId);
}