package dev.skystone;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainController {

    @FXML
    void onClickAboutScene(ActionEvent event) {
    try {
        Parent root = App.loadFXML("aboutScene");

        Stage stage = new Stage();
        stage.setTitle("About");
        stage.setScene(new Scene(root, 1080, 720));

        stage.setX(200);
        stage.setY(100);

        stage.show();

    } catch (Exception e) {
        e.printStackTrace();
    }
    }

    @FXML
    void onClickAfterYearWorkerScene(ActionEvent event) {

    }

    @FXML
    void onClickCityWorkerScene(ActionEvent event) {

    }
    @FXML
    void onClickCityWorkerSalaryScene(ActionEvent event) {

    }

    @FXML
    void onClickClose(ActionEvent event) {

    }

    @FXML
    void onClickHighestOrLowestSalaryScene(ActionEvent event) {

    }

    @FXML
    void onClickLongTimeWorkerScene(ActionEvent event) {

    }

    @FXML
    void onClickNameWorkerScene(ActionEvent event) {

    }

}
