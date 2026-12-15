package org.example;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;
import org.example.FXControllers.AddDescriptionFXController;
import org.springframework.context.ApplicationContext;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class SocketService {
    private static final int port = 45678;
    private static final String host = "127.0.0.1";

    public static boolean tryConnection(String[] args) {
        try(Socket socket = new Socket(host, port);
            OutputStream stream = socket.getOutputStream()){
            if (args.length == 0){
                stream.write("SHOW".getBytes(StandardCharsets.UTF_8));
                return true;
            }
            String command = args[0];
            stream.write(command.getBytes(StandardCharsets.UTF_8));
            return true;
        } catch (Exception e){
            return false;
        }
    }

    public void startServer(Stage stage, ApplicationContext springContext){
        Thread thread = new Thread(() -> {
            try (ServerSocket socket = new ServerSocket(port)){
                while (true){
                    try (Socket client = socket.accept();
                    InputStream input = client.getInputStream()){
                        String line = new String(input.readAllBytes(), StandardCharsets.UTF_8).trim();
                        if (line.equals("SHOW")){
                            continue;
                        }
                        Platform.runLater(() -> {
                            try {
                                FXMLLoader loader = new FXMLLoader(getClass().getResource("/add_description_page.fxml"));
                                loader.setControllerFactory(springContext::getBean);
                                Parent root = loader.load();

                                AddDescriptionFXController controller = loader.getController();
                                controller.setPath(line);

                                stage.getScene().setRoot(root);
                                stage.show();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        });
                    }
                }
            } catch (IOException e){
                e.printStackTrace();
            }
        });
        thread.setDaemon(true);
        thread.start();
    }
}
