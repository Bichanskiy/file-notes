package org.example;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import java.awt.*;
import java.net.URL;

public class MainJavaFX extends Application {

    private ConfigurableApplicationContext springContext;
    private TrayIcon trayIcon;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        SocketService socketService = new SocketService();

        Rectangle2D bounds = Screen.getPrimary().getVisualBounds();

        Platform.setImplicitExit(false);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/find_page.fxml"));
        loader.setControllerFactory(springContext::getBean);

        Parent root = loader.load();

        Scene scene = new Scene(root);

        stage.setScene(scene);

        stage.setTitle("file notes application");
        stage.setWidth(400);
        stage.setHeight(200);
        // stage.initStyle(StageStyle.UNDECORATED);


        setupSystemTray(stage);

        KeyListener keyListener = springContext.getBean(KeyListener.class);
        keyListener.register(stage);

        stage.show();
        stage.setX(bounds.getMaxX() - stage.getWidth());
        stage.setY(bounds.getMaxY() - stage.getHeight());
        socketService.startServer(stage, springContext);
    }

    private void setupSystemTray(Stage stage) {
        if (!SystemTray.isSupported()) {
            System.out.println("Системный трей не поддерживается");
            return;
        }

        // Перехватываем нажатие на крестик окна
        stage.setOnCloseRequest(event -> {
            event.consume();
            stage.hide();
        });

        SystemTray tray = SystemTray.getSystemTray();
        URL imageURL = getClass().getResource("/icon.png");
        Image image = Toolkit.getDefaultToolkit().getImage(imageURL);

        // Меню при нажатии на иконку в трее
        PopupMenu popup = new PopupMenu();

        MenuItem openItem = new MenuItem("Открыть file-notes");
        openItem.addActionListener(e -> Platform.runLater(() -> showStage(stage)));

        MenuItem exitItem = new MenuItem("Выход");
        exitItem.addActionListener(e -> {
            tray.remove(trayIcon);
            springContext.close();
            Platform.exit();
            System.exit(0);
        });

        popup.add(openItem);
        popup.addSeparator();
        popup.add(exitItem);

        trayIcon = new TrayIcon(image, "file-notes", popup);
        trayIcon.setImageAutoSize(true);

        // Двойной клик по иконке в трее (для Windows) также открывает окно
        trayIcon.addActionListener(e -> Platform.runLater(() -> showStage(stage)));

        try {
            tray.add(trayIcon);
        } catch (AWTException e) {
            e.printStackTrace();
        }
    }

    private void showStage(Stage stage) {
        stage.show();
        stage.setIconified(false);
        stage.toFront();
    }

    @Override
    public void init(){
        String[] args = getParameters().getRaw().toArray(new String[0]);

        this.springContext = new SpringApplicationBuilder()
                .sources(FileNotesApplication.class)
                .headless(false)
                .run(args);
    }

    @Override
    public void stop(){
        this.springContext.close();
        Platform.exit();
    }
}
