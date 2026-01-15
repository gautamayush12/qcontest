package com.crio.qcontest.repositories;

import com.crio.qcontest.entities.Question;
import com.crio.qcontest.entities.DifficultyLevel;
import java.util.List;

public interface IQuestionRepository {
    Question save(Question question);
    Question findById(Long id);
    List<Question> findAll();
    List<Question> findByLevel(DifficultyLevel level);
}
