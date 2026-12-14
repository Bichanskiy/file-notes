package org.example;

import org.example.entities.FileEntry;
import org.example.entities.FileEntryWithCleanDescription;
import org.example.repository.FileEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class FileDescriptionService {
    @Autowired
    private FileEntryRepository fileEntryRepository;
    public void saveFileWithCleanDescription(FileEntry fileEntry) {
        StringBuilder cleanDescription = new StringBuilder();
        String description = TextProcessor.normalizeText(fileEntry.getDescription());

        List<String> wordsInDescription = Arrays.asList(
                description.split(" "));

        for (String word : wordsInDescription) {
            cleanDescription.append(TextProcessor.stem(word));
            cleanDescription.append(" ");
        }

        fileEntry.setCleanDescription(cleanDescription.toString().trim());
        fileEntryRepository.save(fileEntry);
    }

    public List<FileEntry> findFileByUserDescription(String userDescription) {
        if (userDescription == null || userDescription.isBlank()) {
            throw new IllegalArgumentException("User description cannot be null or blank");
        }

        StringBuilder cleanUserDescription = new StringBuilder();

        userDescription = TextProcessor.normalizeText(userDescription);
        List<String> wordsInUserDescription = Arrays.asList(
                userDescription.split(" "));
        for (String word : wordsInUserDescription) {
            cleanUserDescription.append(TextProcessor.stem(word));
            cleanUserDescription.append(" ");
        }

        List<FileEntryWithCleanDescription> fileEntryWithCleanDescriptions =
                fileEntryRepository.getFilesWithCleanDescriptions();

        Map<FileEntryWithCleanDescription, Integer> map = new HashMap<>();

        for (FileEntryWithCleanDescription file : fileEntryWithCleanDescriptions) {
            map.put(file, 0);
            for (String wordInFile : file.getDescription().split(" ")) {
                for (String userWord : cleanUserDescription.toString().trim().split(" ")) {
                    if (userWord.equals(wordInFile)) {
                        map.put(file, map.get(file) + 1);
                    }
                }
            }
        }
        List<FileEntryWithCleanDescription> topMatches = map.entrySet().stream()
                .filter(entry -> entry.getValue() > 0)
                .sorted(Map.Entry.<FileEntryWithCleanDescription, Integer>comparingByValue().reversed())
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();

        List<FileEntry> result = new ArrayList<>();
        for (FileEntryWithCleanDescription file : topMatches) {
            result.add(fileEntryRepository.findById(file.getFileId()));
        }
        return result;
    }
}
