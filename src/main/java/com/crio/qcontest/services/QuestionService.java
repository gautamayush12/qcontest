package com.crio.qcontest.services;

import com.crio.qcontest.entities.*;
import com.crio.qcontest.repositories.IQuestionRepository;
import java.util.List;

public class QuestionService {

    private Long idCounter = 0L;
    private IQuestionRepository questionRepository;

    public QuestionService(IQuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public Question createQuestion(String content, DifficultyLevel level) {
        idCounter++;
        Question q = new Question(idCounter, content, level);
        return questionRepository.save(q);
    }

    public List<Question> listQuestions(DifficultyLevel level) {
        if (level == null) {
            return questionRepository.findAll();
        }
        return questionRepository.findByLevel(level);
    }
}
