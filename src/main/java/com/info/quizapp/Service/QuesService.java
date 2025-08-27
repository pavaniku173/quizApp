package com.info.quizapp.Service;

import com.info.quizapp.model.Question;

import java.util.List;

public interface QuesService {
    List<Question> getallques();

    List<Question> getQuesByCategory(String category);

    Question addQuestion(Question question);

    void deleteQuestion(Integer id);

    Question getQuesById(Integer id);

    Question updateQues(Question question);
}
