/*
* File: MainController.java
* Author: Csorba Péter
* Copyright: 2026, Csorba Péter
* Group: Szoft II-N
* Date: 2026-12-17
* Github: https://github.com/Gunkhu
* Licenc: MIT
*/

package com.example;

import java.util.List;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    @FXML
    private TableColumn<Herb, Integer> idCol;

    @FXML
    private TableColumn<Herb, String> nameCol;

    @FXML
    private TableView<Herb> table;

    @FXML

    void initialize(){
        startLoad();
        initCols();
    }
    
    void startLoad(){
        HerbRepo repo = new HerbRepo();
        List<Herb> herbList = repo.getHerbs();
        table.getItems().addAll(herbList);

    }
    void initCols(){
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
    }

    @FXML
    void onClickAboutButton(ActionEvent event) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("Növények");
        alert.setContentText("Herba\nJavaFx\nSzerző: Csorba Péter\nLicenc: MIT\nCsoport: Szoft II-N\nDátum:2026.12.17");
        alert.initOwner(App.currentStage);
        alert.show();
    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
    }

}
