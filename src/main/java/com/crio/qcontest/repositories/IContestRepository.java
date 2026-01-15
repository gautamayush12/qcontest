package com.crio.qcontest.repositories;

import com.crio.qcontest.entities.Contest;
import java.util.List;

public interface IContestRepository {
    Contest save(Contest contest);
    Contest findById(Long id);
    List<Contest> findAll();
    void deleteById(Long id);
}
