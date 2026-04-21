package dev.skystone;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class HighestOrLowestSalaryController {

    @FXML
    private TextField resultField;

    @FXML
    void onClickBackButton(ActionEvent event) {
        App.setRoot("mainScene");
    }

    @FXML
    void onClickSearchHighestButton(ActionEvent event) {

    }

    @FXML
    void onClickSearchLowestButton(ActionEvent event) {

    }

}
