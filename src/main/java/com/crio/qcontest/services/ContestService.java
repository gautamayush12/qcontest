package com.crio.qcontest.services;

import com.crio.qcontest.entities.*;
import com.crio.qcontest.repositories.*;
import java.util.*;

public class ContestService {

    private Long idCounter = 0L;
    private IContestantRepository contestantRepository;
    private IContestRepository contestRepository;
    private IQuestionRepository questionRepository;
    private IUserRepository userRepository;

    public ContestService(IContestantRepository contestantRepository,
                          IContestRepository contestRepository,
                          IQuestionRepository questionRepository,
                          IUserRepository userRepository) {
        this.contestantRepository = contestantRepository;
        this.contestRepository = contestRepository;
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
    }

    public Contest createContest(String name, DifficultyLevel level, Long userId, Integer numQuestions) {

        if (userRepository.findById(userId) == null) {
            throw new RuntimeException("User with an id " + userId + " does not exist");
        }

        List<Question> questions = new ArrayList<>();
        for (Question q : questionRepository.findByLevel(level)) {
            if (questions.size() == numQuestions) break;
            questions.add(q);
        }

        if (questions.size() < numQuestions) {
            throw new RuntimeException("Not enough questions");
        }

        idCounter++;
        Contest contest = new Contest(idCounter, name, level, userId, questions);
        return contestRepository.save(contest);
    }

    public List<Contest> listContests(DifficultyLevel level) {
        List<Contest> result = new ArrayList<>();
        for (Contest c : contestRepository.findAll()) {
            if (level == null || c.getLevel() == level) {
                result.add(c);
            }
        }
        return result;
    }
}
