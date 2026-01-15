package com.crio.qcontest.commands;

import java.util.List;
import com.crio.qcontest.entities.*;
import com.crio.qcontest.services.QuestionService;

public class ListQuestionsCommand implements ICommand {

    private final QuestionService questionService;

    public ListQuestionsCommand(QuestionService questionService) {
        this.questionService = questionService;
    }

    public void invoke(List<String> tokens) {
        DifficultyLevel level = DifficultyLevel.valueOf(tokens.get(1));
        List<Question> questions = questionService.listQuestions(level);

        for (Question q : questions) {
            System.out.println("Question ID: " + q.getId());
            System.out.println("Content: " + q.getContent());
        }
    }
}
