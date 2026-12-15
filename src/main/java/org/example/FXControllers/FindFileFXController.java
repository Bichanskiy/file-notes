package org.example.FXControllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.text.Text;
import org.example.repository_and_services.FileDescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class FindFileFXController {
    @Autowired
    private final ApplicationContext springContext;

    @Autowired
    private FileDescriptionService fileDescriptionService;
    @FXML
    private Button findButton;
    @FXML
    private TextArea userRequestTextArea;
    @FXML
    private Text exceptionText;

    public FindFileFXController(ApplicationContext applicationContext) {
        this.springContext = applicationContext;
    }

    @FXML
    public void click(ActionEvent event) throws IOException {
        exceptionText.setText("");

        String userRequestText = userRequestTextArea.getText();
        if (userRequestText.isBlank() || userRequestText.equals("") || userRequestText.isEmpty()) {
            exceptionText.setText("Введите что нибудь");
            return;
        }

        var result = fileDescriptionService
                .findFileByUserDescription(userRequestText);

        if (result.size() == 0) {
            exceptionText.setText("Ничего не найдено");
            return;
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/result_page.fxml"));
        loader.setControllerFactory(springContext::getBean);

        Parent resultRoot = loader.load();

        ResultFXController resultFXController = loader.getController();
        resultFXController.setFiles(result);

        findButton.getScene().setRoot(resultRoot);
    }
}
