package org.example.repository_and_services;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.example.entities.FileEntry;
import org.example.entities.FileEntryWithCleanDescription;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class FileEntryRepository {
    private final JdbcTemplate jdbcTemplate;

    @PostConstruct
    public void initSchema() {
        String query = "CREATE TABLE IF NOT EXISTS file_entries " +
                "(id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "file_path TEXT NOT NULL UNIQUE, " +
                "description TEXT NOT NULL, " +
                "clean_description TEXT NOT NULL)";
        jdbcTemplate.execute(query);
        String createIndexQuery = "CREATE INDEX IF NOT EXISTS idx_file_entries_description ON file_entries(description)";
        jdbcTemplate.execute(createIndexQuery);
        String createIndexQuery2 = "CREATE INDEX IF NOT EXISTS idx_file_entries_clean_description ON file_entries(clean_description)";
        jdbcTemplate.execute(createIndexQuery2);
    }

    public FileEntry findById(Long id) {
        RowMapper<FileEntry> rm = (resultSet, rowNum) -> new FileEntry(
                resultSet.getString("file_path"),
                resultSet.getString("description"),
                resultSet.getString("clean_description")
        );
        String query = "SELECT file_path, description, clean_description FROM file_entries WHERE id = ?";
        FileEntry result = jdbcTemplate.queryForObject(query, rm, id);
        return result;
    }

    public void save(FileEntry fileEntry) {
        jdbcTemplate.update("INSERT INTO file_entries (file_path, description, clean_description) VALUES (?, ?, ?)",
                fileEntry.getFilePath(), fileEntry.getDescription(), fileEntry.getCleanDescription());
    }

    public List<FileEntryWithCleanDescription> getFilesWithCleanDescriptions() {
        RowMapper<FileEntryWithCleanDescription> rowMapper = (resultSet, rowNum) -> new FileEntryWithCleanDescription(
                resultSet.getLong("id"),
                resultSet.getString("clean_description")
        );
        List<FileEntryWithCleanDescription> result = jdbcTemplate.query("SELECT id, clean_description FROM file_entries", rowMapper);
        return result;
    }
}
