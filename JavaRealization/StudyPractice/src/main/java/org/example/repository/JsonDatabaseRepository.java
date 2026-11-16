package org.example.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;

import org.example.interfaces.DatabaseRepository;
import org.example.model.Database;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class JsonDatabaseRepository implements DatabaseRepository {

    private final Path filePath;

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public JsonDatabaseRepository(Path filePath) {
        this.filePath = filePath;
    }

    @Override
    public Database load() throws IOException {
        if (!Files.exists(filePath)) {
            throw new IOException("Файл database.json не найден: " + filePath);
        }

        try {
            Database database = gson.fromJson(Files.readString(filePath,
                    StandardCharsets.UTF_8), Database.class);

            if (database == null) {
                throw new IOException("Файл database.json пуст.");
            }

            return database;
        } catch (JsonSyntaxException e) {
            throw new IOException("В database.json содержатся некорректные данные.", e);
        }
    }

    @Override
    public void save(Database database) throws IOException {
        Files.writeString(filePath, gson.toJson(database), StandardCharsets.UTF_8);
    }
}
