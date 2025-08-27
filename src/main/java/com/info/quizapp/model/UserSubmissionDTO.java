package com.info.quizapp.model;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
public class UserSubmissionDTO {

    private Integer quesId;
    private String userResponse;

    public UserSubmissionDTO() {
    }

    public UserSubmissionDTO(Integer quesId, String userResponse) {
        this.quesId = quesId;
        this.userResponse = userResponse;
    }

    public Integer getQuesId() {
        return quesId;
    }

    public void setQuesId(Integer quesId) {
        this.quesId = quesId;
    }

    public String getUserResponse() {
        return userResponse;
    }

    public void setUserResponse(String userResponse) {
        this.userResponse = userResponse;
    }



}
