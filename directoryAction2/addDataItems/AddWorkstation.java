package com.example.kursach.directoryAction2.addDataItems;

import com.example.kursach.App;
import com.example.kursach.DB;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class AddWorkstation {
    @FXML
    TextField addHost;
    @FXML
    TextField addOS;
    @FXML
    Label countPC;
    @FXML
    ComboBox<String> cbOfficeForWorkstation;
    @FXML
    Button btRecordWorkstation;
    DB db;
    @FXML
    ImageView ivBack;
    @FXML
    void initialize() throws SQLException, ClassNotFoundException, FileNotFoundException {
        db = new DB();
        cbOfficeForWorkstation.getItems().addAll(db.getOffice());
        db = new DB();
        Image image = new Image(new FileInputStream("src/main/resources/drawable/back.png"));
        ivBack.setImage(image);
        backOnAddData();
    }


    public void backOnAddData(){
        ivBack.setOnMouseClicked(e ->{
            Stage currentStage = (Stage) ivBack.getScene().getWindow();
            currentStage.close();
            FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/directoryAction/addData.fxml"));
            Stage stage = new Stage();
            Scene scene = null;
            try {
                scene = new Scene(wwwLoader.load(), 645, 500);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            stage.setTitle("Добавление данных");
            Image image = null;
            try {
                image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }
            stage.getIcons().add(image);
            stage.setWidth(430);
            stage.setHeight(360);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        });
    }
    @FXML
    public int getCountNumPC() throws SQLException, ClassNotFoundException {
        int count = db.getNumPCForAddWorkstation(cbOfficeForWorkstation.getValue()) + 1;
        countPC.setText("Добавится номер ПК: " + count);

        return count;
    }

    @FXML
    public void insertAddDataFromWorkstation() throws SQLException, ClassNotFoundException {
        String host = addHost.getText().trim();
        String os = addOS.getText().trim();

        String office = cbOfficeForWorkstation.getValue();

        db.insertAddWorkstation(host,os,getCountNumPC(),office);

        countPC.setText("Добавится номер ПК: " + getCountNumPC());
    }

}
