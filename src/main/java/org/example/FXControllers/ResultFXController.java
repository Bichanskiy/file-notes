package org.example.FXControllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import org.example.entities.FileEntry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class ResultFXController {
    @Autowired
    private final ApplicationContext springContext;
    @FXML
    private TableView<FileEntry> fileTable;
    @FXML
    private Button backButton;

    public ResultFXController(ApplicationContext applicationContext) {
        this.springContext = applicationContext;
    }

    public void setFiles(List<FileEntry> fileEntries) {
        fileTable.setItems(FXCollections.observableArrayList(fileEntries));
    }

    @FXML
    public void onBackClick() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/find_page.fxml"));
        loader.setControllerFactory(springContext::getBean);
        Parent mainRoot = loader.load();

        backButton.getScene().setRoot(mainRoot);
    }
}
