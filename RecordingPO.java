package com.example.kursach;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
public class RecordingPO {

    @FXML
    ComboBox<String> cbSelectPO;
    @FXML
    ComboBox<String> cbSelectOffice;
    @FXML
    ComboBox<Integer> cbNumberPCRecord;

    @FXML
    ImageView ivBack5;

    Image image = new Image(new FileInputStream("src/main/resources/drawable/back.png"));

    DB db;

    public RecordingPO() throws FileNotFoundException {
    }

    @FXML
    void initialize() throws SQLException, ClassNotFoundException {
        db = new DB();
        cbSelectPO.getItems().addAll(db.getSoftName());
        cbSelectOffice.getItems().addAll(db.getOffice());
        ivBack5.setImage(image);
        backOnMain();
    }

    public void getNumPCForOffice() throws SQLException, ClassNotFoundException {
        cbNumberPCRecord.getItems().clear();
        cbNumberPCRecord.getItems().addAll(db.addInCBNumPC(cbSelectOffice.getValue()));
    }

    public void insertData() throws SQLException, ClassNotFoundException {
        String nameSoft = cbSelectPO.getValue();
        String office = cbSelectOffice.getValue();
        int numPC = cbNumberPCRecord.getValue();

        db.insertRecord(office,numPC,nameSoft);

    }

    public void backOnMain(){
        ivBack5.setOnMouseClicked(e ->{
            Stage currentStage = (Stage) ivBack5.getScene().getWindow();
            currentStage.close();
            FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/main.fxml"));
            Stage stage = new Stage();
            Scene scene = null;
            try {
                scene = new Scene(wwwLoader.load(), 645, 500);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            Image image = null;
            try {
                image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }
            stage.getIcons().add(image);
            stage.setTitle("Основная");
            stage.setWidth(645);
            stage.setHeight(520);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        });
    }



}
