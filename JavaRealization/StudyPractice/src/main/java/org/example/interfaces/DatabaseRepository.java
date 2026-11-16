package org.example.interfaces;

import org.example.model.Database;
import java.io.IOException;

public interface DatabaseRepository {
    Database load() throws IOException;

    void save(Database database) throws IOException;
}
