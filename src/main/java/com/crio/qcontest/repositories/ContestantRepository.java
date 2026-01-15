package com.crio.qcontest.repositories;

import com.crio.qcontest.entities.Contestant;
import java.util.*;

public class ContestantRepository implements IContestantRepository {

    private List<Contestant> contestants = new ArrayList<>();

    public Contestant save(Contestant contestant) {
        contestants.add(contestant);
        return contestant;
    }

    public Contestant find(Long contestId, Long userId) {
        for (Contestant c : contestants) {
            if (c.getContestId().equals(contestId) && c.getUserId().equals(userId)) {
                return c;
            }
        }
        return null;
    }

    public List<Contestant> findByContestId(Long contestId) {
        List<Contestant> result = new ArrayList<>();
        for (Contestant c : contestants) {
            if (c.getContestId().equals(contestId)) {
                result.add(c);
            }
        }
        return result;
    }

    public void delete(Long contestId, Long userId) {
        contestants.removeIf(c ->
                c.getContestId().equals(contestId) && c.getUserId().equals(userId));
    }
}
