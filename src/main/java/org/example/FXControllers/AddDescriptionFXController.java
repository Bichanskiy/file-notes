package org.example.FXControllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import lombok.Getter;
import lombok.Setter;
import org.example.entities.FileEntry;
import org.example.repository_and_services.FileDescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
public class AddDescriptionFXController {
    @Autowired
    private FileDescriptionService fileDescriptionService;
    @FXML
    private TextArea descriptionText;
    @FXML
    private Button addDescriptionButton;

    private String path;

    @FXML
    private void click(ActionEvent event) {
        String description = descriptionText.getText();
        FileEntry fe = new FileEntry(this.path, description);
        fileDescriptionService.saveFileWithCleanDescription(fe);

        addDescriptionButton.getScene().getWindow().hide();
        descriptionText.clear();
    }
}
