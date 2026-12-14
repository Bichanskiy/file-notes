package org.example;

import org.example.entities.FileEntry;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class FileNotesApplication {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(FileNotesApplication.class, args);

        WorkerBean worker = context.getBean(WorkerBean.class);

        worker.saveFile("/docs/ueban.txt", "Отчет о главных уебанах этого года");
        worker.saveFile("/docs/declaraciya.xls", "Декларация за последний год");
        worker.saveFile("/uu/gg", "Сколько каток выебано сегодня отчет");
        worker.saveFile("/ff/pp", "Выебанные телочки отчет");

        List<FileEntry> result = worker.findByDescription("отчет о выебанном");
        for (FileEntry fileEntry : result) {
            System.out.println(fileEntry.getDescription());
            System.out.println(fileEntry.getFilePath());
        }
    }
}
