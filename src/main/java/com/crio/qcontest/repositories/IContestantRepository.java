package com.crio.qcontest.repositories;

import com.crio.qcontest.entities.Contestant;
import java.util.List;

public interface IContestantRepository {
    Contestant save(Contestant contestant);
    Contestant find(Long contestId, Long userId);
    List<Contestant> findByContestId(Long contestId);
    void delete(Long contestId, Long userId);
}
