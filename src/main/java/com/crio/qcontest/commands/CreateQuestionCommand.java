package com.crio.qcontest.commands;

import java.util.List;
import com.crio.qcontest.entities.*;
import com.crio.qcontest.services.QuestionService;

public class CreateQuestionCommand implements ICommand {

    private final QuestionService questionService;

    public CreateQuestionCommand(QuestionService questionService) {
        this.questionService = questionService;
    }

    public void invoke(List<String> tokens) {
        String content = tokens.get(1);
        DifficultyLevel level = DifficultyLevel.valueOf(tokens.get(2));
        Question q = questionService.createQuestion(content, level);
        System.out.println("Question ID: " + q.getId());
    }
}
