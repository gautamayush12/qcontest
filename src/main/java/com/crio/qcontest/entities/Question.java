package com.crio.qcontest.entities;

import java.util.ArrayList;
import java.util.List;

public class Question {

    private Long id;
    private String content;
    private DifficultyLevel level;
    private Integer votes;

    public List<Long> replyUsers;
    public List<String> replies;

    public Question(Long id, String content, DifficultyLevel level) {
        this.id = id;
        this.content = content;
        this.level = level;
        this.votes = 0;
        this.replyUsers = new ArrayList<>();
        this.replies = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public DifficultyLevel getLevel() {
        return level;
    }

    public Integer getVotes() {
        return votes;
    }

    public void incrementVotes() {
        this.votes++;
    }
}
