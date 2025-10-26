package com.conversationalist.timer.interfaces;

import com.conversationalist.timer.exceptions.StorageException;
import java.util.List;


public interface Persistable<T> {
    boolean save(T data) throws StorageException;
    T load(String id) throws StorageException;
    boolean delete(String id) throws StorageException;
    List<T> loadAll() throws StorageException;
}