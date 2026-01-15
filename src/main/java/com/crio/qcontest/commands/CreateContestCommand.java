package com.crio.qcontest.commands;

import java.util.List;
import com.crio.qcontest.entities.*;
import com.crio.qcontest.services.ContestService;

public class CreateContestCommand implements ICommand {

    private final ContestService contestService;

    public CreateContestCommand(ContestService contestService) {
        this.contestService = contestService;
    }

    public void invoke(List<String> tokens) {
        String name = tokens.get(1);
        DifficultyLevel level = DifficultyLevel.valueOf(tokens.get(2));
        Long userId = Long.parseLong(tokens.get(3));
        Integer numQuestions = Integer.parseInt(tokens.get(4));

        Contest contest = contestService.createContest(name, level, userId, numQuestions);
        System.out.println(
                "Contest Created: " + contest.getName() +
                        " (ID: " + contest.getId() + ")"
        );
    }
}
