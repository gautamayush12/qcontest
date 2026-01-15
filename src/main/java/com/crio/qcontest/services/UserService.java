package com.crio.qcontest.services;

import com.crio.qcontest.entities.User;
import com.crio.qcontest.repositories.IUserRepository;
import java.util.List;

public class UserService {

    private Long idCounter = 0L;
    private IUserRepository userRepository;

    public UserService(IUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String name) {
        idCounter++;
        User user = new User(idCounter, name);
        return userRepository.save(user);
    }

    public List<User> showLeaderBoard(String order) {
        List<User> users = userRepository.findAll();
        users.sort((a, b) ->
                order.equals("ASC") ? a.getScore() - b.getScore() : b.getScore() - a.getScore());
        return users;
    }
}
