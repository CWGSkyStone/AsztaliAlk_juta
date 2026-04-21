package dev.skystone;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class LongTimeWorkerSalarySceneController {

    @FXML
    private TextField searchForYearField;

    @FXML
    private TextField searchForYearResultField;

    @FXML
    void onClickBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

    @FXML
    void onClickSearchButton(ActionEvent event) {

    }

}
