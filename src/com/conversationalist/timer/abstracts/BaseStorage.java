package com.conversationalist.timer.abstracts;

import com.conversationalist.timer.interfaces.Persistable;
import com.conversationalist.timer.exceptions.StorageException;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseStorage<T> implements Persistable<T> {
    protected String filePath;
    protected List<T> data;

    public BaseStorage(String filePath) {
        this.filePath = filePath;
        this.data = new ArrayList<>();
    }

    // Abstract methods for serialization
    protected abstract String serialize(T item) throws StorageException;
    protected abstract T deserialize(String data) throws StorageException;

    @Override
    public List<T> loadAll() throws StorageException {
        return new ArrayList<>(data);
    }

    protected String getFilePath() {
        return filePath;
    }
}