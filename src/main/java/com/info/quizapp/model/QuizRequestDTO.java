package com.info.quizapp.model;

public class QuizRequestDTO {

    private String title;
    private String category;
    private Integer numOfQues;

    public QuizRequestDTO() {
    }

    public QuizRequestDTO(String title, String category, Integer numOfQues) {
        this.title = title;
        this.category = category;
        this.numOfQues = numOfQues;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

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
}
