package com.crio.qcontest.entities;

import java.util.List;

public class Contest {

    private Long id;
    private String name;
    private DifficultyLevel level;
    private Long creatorId;
    private List<Question> questions;

    public Contest(Long id, String name, DifficultyLevel level, Long creatorId, List<Question> questions) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.creatorId = creatorId;
        this.questions = questions;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public DifficultyLevel getLevel() {
        return level;
    }

    public Long getCreatorId() {
        return creatorId;
    }

    public List<Question> getQuestions() {
        return questions;
    }
}
