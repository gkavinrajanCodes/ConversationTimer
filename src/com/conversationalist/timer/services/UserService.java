package com.conversationalist.timer.services;

import com.conversationalist.timer.models.Achievement;
import com.conversationalist.timer.models.User;
import com.conversationalist.timer.storage.UserStorage;
import com.conversationalist.timer.exceptions.StorageException;

public class UserService {
    private UserStorage userStorage;

    public UserService() {
        this.userStorage = new UserStorage();
    }

    public int calculateLevel(int experience) {
        return (experience / 100) + 1;
    }

    public void awardExperience(User user, int xp) {
        user.addExperience(xp);
    }

    public void unlockAchievement(User user, Achievement achievement) {
        user.unlockAchievement(achievement);
    }

    public void saveUser(User user) throws StorageException {
        userStorage.save(user);
    }

    public User loadUser(String userId) throws StorageException {
        return userStorage.load(userId);
    }

    public User loadUserByUsername(String username) throws StorageException {
        return userStorage.loadByUsername(username);
    }

    public User createNewUser(String username) {
        return new User(username);
    }
}
