package com.info.quizapp.ServiceImpl;

import com.info.quizapp.model.Question;
import com.info.quizapp.Dao.QuesDao;
import com.info.quizapp.Service.QuesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuesServiceImpl implements QuesService {
    @Autowired
    QuesDao quesDao;

    @Override
    public List<Question> getallques() {
        return quesDao.findAll();
    }

    @Override
    public List<Question> getQuesByCategory(String category) {
        return quesDao.getQuesByCategory(category);
    }

    @Override
    public Question addQuestion(Question question) {
        return quesDao.save(question);
    }

    @Override
    public void deleteQuestion(Integer id) {
        quesDao.deleteById(id);
    }

    @Override
    public Question getQuesById(Integer id) {
        Question ques= quesDao.findById(id).orElse(null);
        if(ques==null){
            throw new RuntimeException("question  not found with id :" +id);
        }
        return ques;
    }

    @Override
    public Question updateQues(Question question) {
        Optional<Question> existingQues= quesDao.findById(question.getId());
        if(existingQues.isPresent()){
            return quesDao.save(question);
        }else
            throw new RuntimeException("question with id" + question.getId()+ "not found");
    }
}
