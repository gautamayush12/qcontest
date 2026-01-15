package com.crio.qcontest.entities;

public class Contestant {

    private Long contestId;
    private Long userId;
    private Integer score;

    public Contestant(Long contestId, Long userId) {
        this.contestId = contestId;
        this.userId = userId;
        this.score = 0;
    }

    public Long getContestId() {
        return contestId;
    }

    public Long getUserId() {
        return userId;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}
