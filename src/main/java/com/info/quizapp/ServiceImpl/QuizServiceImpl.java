package com.info.quizapp.ServiceImpl;

import com.info.quizapp.Dao.QuesDao;
import com.info.quizapp.Dao.QuizDao;
import com.info.quizapp.Service.QuizService;
import com.info.quizapp.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuizServiceImpl implements QuizService {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuesDao quesDao;

   /** @Override
    public Quiz createQuiz(String category, Integer numOfQues, String title) {

        List<Question> questions= quesDao.findRandomQuesByCategory(category,numOfQues);

        Quiz quiz= new Quiz();

        quiz.setTitle(title);
        quiz.setQuestions(questions);
         return quizDao.save(quiz);


    } **/

    @Override
    public Quiz createQuiz(QuizRequestDTO quizDTO) {
        List<Question> questions = quesDao.findRandomQuesByCategory(quizDTO.getCategory(),quizDTO.getNumOfQues());

        if (questions.isEmpty()) {
            throw new RuntimeException("No questions found for category: " + quizDTO.getCategory());
        }

        for (Question q : questions) {
            System.out.println("Question ID: " + q.getId());
        }

        Quiz quiz = new Quiz();
        quiz.setTitle(quizDTO.getTitle());
        quiz.setCategory(quizDTO.getCategory());
        quiz.setNumOfQues(quizDTO.getNumOfQues());
        quiz.setQuestions(questions);
        return quizDao.save(quiz);
    }

    @Override
    public List<QuestionWrapper> getQuizQues(Integer id) {
        Optional<Quiz> quiz= quizDao.findById(id);

        List<Question> quesFromDb= quiz.get().getQuestions();
        List<QuestionWrapper> quesForUser =new ArrayList<>();

        for(Question q: quesFromDb){
            QuestionWrapper qw= new QuestionWrapper(q.getId(),q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());
            quesForUser.add(qw);
        }
        return quesForUser;
    }

    @Override
    public Integer calUserScore(Integer id, List<UserSubmissionDTO> userAnswers) {
        Optional<Quiz> noquiz= quizDao.findById(id);
        if(noquiz.isEmpty()){
            return 0;
        }
        Quiz quiz = noquiz.get();
        List<Question> quizQuestionsFromDb= quiz.getQuestions();

        Map<Integer, Question> questionMap = new HashMap<>();
        for (Question q : quizQuestionsFromDb) {
            questionMap.put(q.getId(), q);
        }

        int rightans=0;
        for(UserSubmissionDTO userResponse : userAnswers){
            Question matchingQuestion = questionMap.get(userResponse.getQuesId());

            if(matchingQuestion!=null){
                if(userResponse.getUserResponse()!=null && userResponse.getUserResponse().equals(matchingQuestion.getRightAnswer())){
                    rightans++;
                }
            }
        }

        return rightans;
    }


}




