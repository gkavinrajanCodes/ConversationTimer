package com.conversationalist.timer.storage;

import com.conversationalist.timer.exceptions.StorageException;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileManager {
    public static void ensureDirectoryExists(String path) throws StorageException {
        File directory = new File(path);
        if (!directory.exists()) {
            if (!directory.mkdirs()) {
                throw new StorageException("Could not create directory: " + path);
            }
        }
    }

    public static void writeToFile(String path, String content) throws StorageException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write(content);
        } catch (IOException e) {
            throw new StorageException("Could not write to file: " + path, e);
        }
    }

    public static String readFromFile(String path) throws StorageException {
        try {
            return new String(Files.readAllBytes(Paths.get(path)));
        } catch (IOException e) {
            throw new StorageException("Could not read from file: " + path, e);
        }
    }

    public static boolean fileExists(String path) {
        return new File(path).exists();
    }

    public static boolean deleteFile(String path) {
        return new File(path).delete();
    }
}
