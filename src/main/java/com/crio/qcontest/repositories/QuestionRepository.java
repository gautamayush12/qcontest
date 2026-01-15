package com.crio.qcontest.repositories;

import com.crio.qcontest.entities.*;
import java.util.*;

public class QuestionRepository implements IQuestionRepository {

    private Map<Long, Question> questions = new HashMap<>();

    public Question save(Question question) {
        questions.put(question.getId(), question);
        return question;
    }

    public Question findById(Long id) {
        return questions.get(id);
    }

    public List<Question> findAll() {
        return new ArrayList<>(questions.values());
    }

    public List<Question> findByLevel(DifficultyLevel level) {
        List<Question> result = new ArrayList<>();
        for (Question q : questions.values()) {
            if (q.getLevel() == level) {
                result.add(q);
            }
        }
        return result;
    }
}
