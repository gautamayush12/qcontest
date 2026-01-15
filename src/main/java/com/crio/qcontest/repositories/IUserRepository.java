package com.crio.qcontest.repositories;

import com.crio.qcontest.entities.User;
import java.util.List;

public interface IUserRepository {
    User save(User user);
    User findById(Long id);
    List<User> findAll();
}
