package com.conversationalist.timer.storage;

import com.conversationalist.timer.abstracts.BaseStorage;
import com.conversationalist.timer.exceptions.StorageException;
import com.conversationalist.timer.models.TimerSession;
import java.io.*;

public class SessionStorage extends BaseStorage<TimerSession> {
    private static final String DATA_DIR = "data/";
    
    public SessionStorage() {
        super(DATA_DIR + "sessions/");
        try {
            FileManager.ensureDirectoryExists(DATA_DIR);
            FileManager.ensureDirectoryExists(filePath);
        } catch (StorageException e) {
            System.err.println("Could not create storage directory: " + e.getMessage());
        }
    }

    @Override
    public boolean save(TimerSession session) throws StorageException {
        try {
            String sessionFile = filePath + session.getSessionId() + ".dat";
            try (ObjectOutputStream oos = new ObjectOutputStream(
                    new FileOutputStream(sessionFile))) {
                oos.writeObject(session);
            }
            return true;
        } catch (IOException e) {
            throw new StorageException("Could not save session", e);
        }
    }

    @Override
    public TimerSession load(String sessionId) throws StorageException {
        try {
            String sessionFile = filePath + sessionId + ".dat";
            if (!FileManager.fileExists(sessionFile)) {
                throw new StorageException("Session file not found: " + sessionId);
            }
            try (ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream(sessionFile))) {
                return (TimerSession) ois.readObject();
            }
        } catch (IOException | ClassNotFoundException e) {
            throw new StorageException("Could not load session", e);
        }
    }

    @Override
    public boolean delete(String sessionId) throws StorageException {
        String sessionFile = filePath + sessionId + ".dat";
        return FileManager.deleteFile(sessionFile);
    }

    @Override
    protected String serialize(TimerSession session) throws StorageException {
        return null;
    }

    @Override
    protected TimerSession deserialize(String data) throws StorageException {
        return null;
    }
}
