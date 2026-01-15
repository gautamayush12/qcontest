package com.crio.qcontest.repositories;

import com.crio.qcontest.entities.Contest;
import java.util.*;

public class ContestRepository implements IContestRepository {

    private Map<Long, Contest> contests = new HashMap<>();

    public Contest save(Contest contest) {
        contests.put(contest.getId(), contest);
        return contest;
    }

    public Contest findById(Long id) {
        return contests.get(id);
    }

    public List<Contest> findAll() {
        return new ArrayList<>(contests.values());
    }

    public void deleteById(Long id) {
        contests.remove(id);
    }
}
