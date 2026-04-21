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
        App.setRoot("afterYearWorkerScene");
    }

    @FXML
    void onClickCityWorkerScene(ActionEvent event) {
        App.setRoot("cityWorkerScene");
    }
    @FXML
    void onClickCityWorkerSalaryScene(ActionEvent event) {
        App.setRoot("cityWorkerSalaryScene");
    }

    @FXML
    void onClickClose(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
        .getScene()
        .getWindow();

        stage.close();
    }

    @FXML
    void onClickHighestOrLowestSalaryScene(ActionEvent event) {
        App.setRoot("highestOrLowestSalaryScene");
    }

    @FXML
    void onClickLongTimeWorkerScene(ActionEvent event) {
        App.setRoot("longTimeWorkerSalaryScene");
    }

    @FXML
    void onClickNameWorkerScene(ActionEvent event) {
        App.setRoot("nameWorkerScene");
    }

}
