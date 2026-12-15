package org.example;

import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.NativeHookException;
import com.github.kwhat.jnativehook.keyboard.NativeKeyEvent;
import com.github.kwhat.jnativehook.keyboard.NativeKeyListener;
import jakarta.annotation.PreDestroy;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.awt.event.InputEvent;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

@Component
public class KeyListener implements NativeKeyListener {
    @Autowired
    private final ApplicationContext context;

    private Stage stage;

    public KeyListener(ApplicationContext context) {
        this.context = context;
    }

    public void register(Stage stage) {
        this.stage = stage;
        Logger logger = Logger.getLogger(GlobalScreen.class.getPackage().getName());
        logger.setLevel(Level.OFF);
        logger.setUseParentHandlers(false);

        try {
            GlobalScreen.registerNativeHook();
            GlobalScreen.addNativeKeyListener(this);
        } catch (NativeHookException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void nativeKeyPressed(NativeKeyEvent e) {
        boolean isCtrlOrCmd = (e.getModifiers() & (NativeKeyEvent.CTRL_MASK | NativeKeyEvent.META_MASK)) != 0;
        boolean isShift = (e.getModifiers() & NativeKeyEvent.SHIFT_MASK) != 0;

        if (isCtrlOrCmd && isShift && e.getKeyCode() == NativeKeyEvent.VC_L) {
            if (stage != null) {
                Platform.runLater(() -> {
                    try{
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/find_page.fxml"));
                        loader.setControllerFactory(context::getBean);
                        Parent root = loader.load();
                        stage.getScene().setRoot(root);
                        stage.show();
                        stage.setIconified(false);
                        stage.toFront();
                        stage.requestFocus();
                    } catch (IOException a){
                        a.printStackTrace();
                    }
                });
            }
        }
    }

    @PreDestroy
    public void unregister() {
        try {
            GlobalScreen.removeNativeKeyListener(this);
            GlobalScreen.unregisterNativeHook();
        } catch (NativeHookException e) {
            e.printStackTrace();
        }
    }

}
