package com.crio.qcontest.entities;

public class User {

    private Long id;
    private String name;
    private Integer score;

    public User(Long id, String name) {
        this.id = id;
        this.name = name;
        this.score = 1500;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}
