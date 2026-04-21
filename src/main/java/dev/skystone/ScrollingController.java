package dev.skystone;

import java.util.ArrayList;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class ScrollingController {

    @FXML
    private TextField IDField;

    @FXML
    private TextField birthDateField;

    @FXML
    private TextField birthPlaceField;

    @FXML
    private TextField bonusField;

    @FXML
    private TextField cityField;

    @FXML
    private TextField hireDateField;

    @FXML
    private TextField mothersNameField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField salaryField;

    @FXML
    private TextField streetField;

    List<Worker> workerList = new ArrayList<>();
    int actualWorkerIndex = 0;

    @FXML
    void initialize() {
        this.workerList = FileHandler.readFile();
        fillField(0);
    }

    void fillField(int index){
        Worker worker = workerList.get(index);
        IDField.setText(String.valueOf(worker.getId()));
        nameField.setText(worker.getName());
        mothersNameField.setText(worker.getMothersName());
        cityField.setText(worker.getCity());
        streetField.setText(worker.getAddress());
        salaryField.setText(String.valueOf(worker.getSalary()));
        bonusField.setText(String.valueOf(worker.getBonus()));
        hireDateField.setText(String.valueOf(worker.getHireDate()));
        birthDateField.setText(String.valueOf(worker.getBirthDate()));
        birthPlaceField.setText(worker.getBirthPlace());
    }

    @FXML
    void onClickNextButton(ActionEvent event) {
        actualWorkerIndex++;
        fillField(actualWorkerIndex);
    }

    @FXML
    void onClickPreviousButton(ActionEvent event) {
        actualWorkerIndex--;
        fillField(actualWorkerIndex);
    }

}
