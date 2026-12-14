package com.example.service;

import com.example.model.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
    private Map<Integer, User> userMap;

    public UserService() {
        userMap = new HashMap<>();
    }

    public User addUser(User userRequest) {
        userMap.put(userRequest.getId(), userRequest);
        return userRequest;
    }

    public User getUserById(int id) {
        return userMap.get(id);
    }

    public List<User> getAllUsers() {
        return List.copyOf(userMap.values());
    }

    public boolean deleteUserById(int id) {
        return userMap.remove(id) != null;
    }

    public String deleteAllUsers() {
        userMap.clear();
        return "All users deleted successfully";
    }

    public User updateUser(int id, User userRequest) {
        if (userMap.containsKey(id)) {
            userMap.put(id, userRequest);
            return userRequest;
        }
        return null;
    }

}
