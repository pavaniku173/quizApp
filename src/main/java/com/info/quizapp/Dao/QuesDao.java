package com.info.quizapp.Dao;

import com.info.quizapp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface QuesDao extends JpaRepository<Question,Integer> {

    List<Question> getQuesByCategory(String Category);


    @Query(value= "SELECT TOP (:numOfQues) * FROM question q WHERE q.category=:category ORDER BY NEWID()", nativeQuery=true)
    List<Question> findRandomQuesByCategory(@Param("category")  String category, @Param("numOfQues") Integer numOfQues);
}
