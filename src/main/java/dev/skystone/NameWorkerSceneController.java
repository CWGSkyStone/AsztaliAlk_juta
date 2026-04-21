package dev.skystone;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class NameWorkerSceneController {

    @FXML
    private TextField searchForNameField;

    @FXML
    private TextField searchForNameResultField;

    @FXML
    void onClickBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

    @FXML
    void onClickSearchButton(ActionEvent event) {

    }

}
