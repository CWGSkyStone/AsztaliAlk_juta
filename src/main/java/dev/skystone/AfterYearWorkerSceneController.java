package dev.skystone;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class AfterYearWorkerSceneController {

    @FXML
    private TextField afterYearWorkerResultField;

    @FXML
    private TextField afterYearWorkerSearchField;

    @FXML
    void onClickBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

    @FXML
    void onClickSearchButton(ActionEvent event) {

    }

}
