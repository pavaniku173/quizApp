package com.info.quizapp.Service;

import com.info.quizapp.model.QuestionWrapper;
import com.info.quizapp.model.Quiz;
import com.info.quizapp.model.QuizRequestDTO;
import com.info.quizapp.model.UserSubmissionDTO;

import java.util.List;

public interface QuizService {

    Quiz createQuiz(QuizRequestDTO quizDTO);

    List<QuestionWrapper> getQuizQues(Integer id);

    Integer calUserScore(java.lang.Integer id, List<UserSubmissionDTO> userAnswers);
}
