package com.info.quizapp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    private String category;
    private Integer numOfQues;

    @ManyToMany(cascade = CascadeType.ALL) // Use CascadeType.ALL or MERGE/PERSIST if you want questions to be saved/updated with quiz
    @JoinTable(
            name = "quiz_questions", // This will be the name of your join table
            joinColumns = @JoinColumn(name = "quiz_id", referencedColumnName = "id"), // Links to Quiz's ID
            inverseJoinColumns = @JoinColumn(name = "question_id", referencedColumnName = "id") // Links to Question's ID
    )
    private List<Question> questions = new ArrayList<>(); // Initialize to avoid NPE


    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getNumOfQues() {
        return numOfQues;
    }

    public void setNumOfQues(Integer numOfQues) {
        this.numOfQues = numOfQues;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Question> getQuestions() {
        return questions;
    }


    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }
}
