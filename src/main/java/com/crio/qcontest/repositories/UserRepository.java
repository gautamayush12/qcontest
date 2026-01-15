package com.crio.qcontest.repositories;

import com.crio.qcontest.entities.User;
import java.util.*;

public class UserRepository implements IUserRepository {

    private Map<Long, User> users = new HashMap<>();

    public User save(User user) {
        users.put(user.getId(), user);
        return user;
    }

    public User findById(Long id) {
        return users.get(id);
    }

    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }
}
