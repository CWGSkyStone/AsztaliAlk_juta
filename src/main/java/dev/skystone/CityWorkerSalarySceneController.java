package dev.skystone;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class CityWorkerSalarySceneController {

    @FXML
    private TextField cityWorkerSalaryField;

    @FXML
    private TextField cityWorkerSalaryResultField;

    @FXML
    void onClickBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

    @FXML
    void onClickSearchButton(ActionEvent event) {

    }

}
