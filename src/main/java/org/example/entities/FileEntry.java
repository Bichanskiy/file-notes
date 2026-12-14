package org.example.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FileEntry {
    private String filePath;
    private String description;
    private String cleanDescription;

    public FileEntry(String filePath, String description) {
        this.filePath = filePath;
        this.description = description;
    }

    public FileEntry(String filePath, String description, String cleanDescription) {
        this.filePath = filePath;
        this.description = description;
        this.cleanDescription = cleanDescription;
    }
}
