package org.example;

import javafx.application.Application;
import org.example.entities.FileEntry;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class FileNotesApplication {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(FileNotesApplication.class, args);

        Application.launch(MainJavaFX.class, args);
    }
}
