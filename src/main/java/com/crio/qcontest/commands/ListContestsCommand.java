package com.crio.qcontest.commands;

import java.util.List;
import com.crio.qcontest.entities.*;
import com.crio.qcontest.services.ContestService;

public class ListContestsCommand implements ICommand {

    private final ContestService contestService;

    public ListContestsCommand(ContestService contestService) {
        this.contestService = contestService;
    }

    public void invoke(List<String> tokens) {
        DifficultyLevel level = DifficultyLevel.valueOf(tokens.get(1));
        List<Contest> contests = contestService.listContests(level);

        for (Contest c : contests) {
            System.out.println(
                    "Contest: " + c.getName() +
                            " | ID: " + c.getId()
            );
        }
    }
}
