package com.conversationalist.timer.storage;

import com.conversationalist.timer.abstracts.BaseStorage;
import com.conversationalist.timer.exceptions.StorageException;
import com.conversationalist.timer.models.User;
import java.io.*;

public class UserStorage extends BaseStorage<User> {
    private static final String DATA_DIR = "data/";
    
    public UserStorage() {
        super(DATA_DIR + "users/");
        try {
            FileManager.ensureDirectoryExists(DATA_DIR);
            FileManager.ensureDirectoryExists(filePath);
        } catch (StorageException e) {
            System.err.println("Could not create storage directory: " + e.getMessage());
        }
    }

    @Override
    public boolean save(User user) throws StorageException {
        try {
            String userFile = filePath + user.getUserId() + ".dat";
            try (ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(userFile))) {
                oos.writeObject(user);
            }
            return true;
        } catch (IOException e) {
            throw new StorageException("Could not save user", e);
        }
    }

    @Override
    public User load(String userId) throws StorageException {
        try {
            String userFile = filePath + userId + ".dat";
            if (!FileManager.fileExists(userFile)) {
                throw new StorageException("User file not found: " + userId);
            }
            try (ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream(userFile))) {
                return (User) ois.readObject();
            }
        } catch (IOException | ClassNotFoundException e) {
            throw new StorageException("Could not load user", e);
        }
    }

    @Override
    public boolean delete(String userId) throws StorageException {
        String userFile = filePath + userId + ".dat";
        return FileManager.deleteFile(userFile);
    }

    @Override
    protected String serialize(User user) throws StorageException {
        // Not used in this implementation (using Java serialization instead)
        return null;
    }

    @Override
    protected User deserialize(String data) throws StorageException {
        // Not used in this implementation (using Java serialization instead)
        return null;
    }

    public User loadByUsername(String username) throws StorageException {
        File dir = new File(filePath);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".dat"));
        
        if (files != null) {
            for (File file : files) {
                try (ObjectInputStream ois = new ObjectInputStream(
                        new FileInputStream(file))) {
                    User user = (User) ois.readObject();
                    if (user.getUsername().equals(username)) {
                        return user;
                    }
                } catch (IOException | ClassNotFoundException e) {
                    // Continue searching
                }
            }
        }
        throw new StorageException("User not found: " + username);
    }
}
