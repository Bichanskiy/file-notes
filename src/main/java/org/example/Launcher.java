package org.example;

import javafx.application.Application;

public class Launcher {
    public static void main(String[] args) {
        if (SocketService.tryConnection(args)){
            return;
        }
        Application.launch(MainJavaFX.class, args);
    }
}
