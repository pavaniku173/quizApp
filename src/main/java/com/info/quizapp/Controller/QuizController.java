package com.info.quizapp.Controller;

import com.info.quizapp.Service.QuizService;
import com.info.quizapp.model.QuestionWrapper;
import com.info.quizapp.model.Quiz;
import com.info.quizapp.model.QuizRequestDTO;
import com.info.quizapp.model.UserSubmissionDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("/createQuiz")
    public Quiz createQuiz(@RequestBody QuizRequestDTO quizDTO){
        System.out.println("quiz created succesfully");
        return quizService.createQuiz(quizDTO);

    }

    @GetMapping("/{id}")
    public List<QuestionWrapper> getQuizQues(@PathVariable("id") Integer id){
        System.out.println("fetching quiz questions based on quiz id");
      return quizService.getQuizQues(id);
    }
@PostMapping("/submit/{Quizid}")
public Integer submitQuiz(@PathVariable("Quizid") Integer id ,@RequestBody List<UserSubmissionDTO> userAnswers){

    return quizService.calUserScore(id,userAnswers);
}


}
