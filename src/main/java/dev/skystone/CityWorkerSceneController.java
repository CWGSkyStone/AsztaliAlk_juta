package dev.skystone;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class CityWorkerSceneController {

    @FXML
    private TextField numberOfWorkersField;

    @FXML
    private TextField searchForNumberOfWorkersField;

    @FXML
    void onClickBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

    @FXML
    void onClickSearchButton(ActionEvent event) {

    }

}
