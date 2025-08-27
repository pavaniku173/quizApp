package com.info.quizapp.Controller;

import com.info.quizapp.model.Question;
import com.info.quizapp.Service.QuesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

            @Autowired
            QuesService quesService;

    @GetMapping("/allquestions")
         public List<Question> getallques(){
             return quesService.getallques();
         }

         @GetMapping("/category/{category}")
         public List<Question> getQuesByCategory(@PathVariable("category")  String category){
        return quesService.getQuesByCategory(category);

         }
         @PostMapping("/addQuestion")
         public Question addQuestion(@RequestBody Question question){
         return quesService.addQuestion(question);
         }

         @DeleteMapping("/deletequestion/{id}")
    public void deleteQuestion( @PathVariable("id") Integer id){
        quesService.deleteQuestion(id);
         }

         @GetMapping("/{id}")
         public Question getQuesById(@PathVariable("id") Integer id){
           return quesService.getQuesById(id);
         }

         @PutMapping("update")
         public Question updateQues(@RequestBody Question question){
          return quesService.updateQues(question);

         }
}
