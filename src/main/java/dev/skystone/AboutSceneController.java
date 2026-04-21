package dev.skystone;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.stage.Stage;

public class AboutSceneController {

    @FXML
    void onClickClose(ActionEvent event) {
    Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
            .getScene()
            .getWindow();

    stage.close();
    }

}
