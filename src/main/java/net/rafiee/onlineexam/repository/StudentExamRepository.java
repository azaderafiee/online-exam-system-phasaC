package net.rafiee.onlineexam.repository;

import net.rafiee.onlineexam.entity.Exam;
import net.rafiee.onlineexam.entity.StudentExam;
import net.rafiee.onlineexam.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentExamRepository extends JpaRepository<StudentExam, Long> {


    Optional<StudentExam> findByStudentAndExam(User student, Exam exam);


    boolean existsByStudentAndExam(User student, Exam exam);


    List<StudentExam> findByExam(Exam exam);


    List<StudentExam> findByStudent(User student);


    List<StudentExam> findByStudentAndIsCompletedTrue(User student);


    List<StudentExam> findByStudentAndIsCompletedFalse(User student);


    long countByExam(Exam exam);


    long countByExamAndIsCompletedTrue(Exam exam);


    @Query("SELECT se FROM StudentExam se WHERE se.student = :student AND se.exam.course.id = :courseId")
    List<StudentExam> findByStudentAndCourseId(@Param("student") User student, @Param("courseId") Long courseId);


    @Query("DELETE FROM StudentExam se WHERE se.student.id = :studentId AND se.exam.course.id = :courseId")
    void deleteByStudentIdAndCourseId(@Param("studentId") Long studentId, @Param("courseId") Long courseId);
}