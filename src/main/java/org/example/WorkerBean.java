package org.example;

import org.example.entities.FileEntry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WorkerBean {
    @Autowired
    private FileDescriptionService fileDescriptionService;

    public void saveFile(String path, String description) {
        FileEntry fileEntry = new FileEntry(path, description);
        fileDescriptionService.saveFileWithCleanDescription(fileEntry);
    }

    public List<FileEntry> findByDescription(String description) {
        return fileDescriptionService.findFileByUserDescription(description);
    }
}
