package com.example.kursach;

import com.example.kursach.entity.DownloadPOE;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class DownloadPO {
    @FXML
    ComboBox<String> cbOffice;

    @FXML
    ComboBox<Integer> cbNum;

    @FXML
    Label label;
    @FXML
    ImageView ivBack2;

    Image image = new Image(new FileInputStream("src/main/resources/drawable/back.png"));

    private DB db;

    public DownloadPO() throws FileNotFoundException {
    }

    @FXML
    void initialize() throws SQLException, ClassNotFoundException {
        db = new DB();
        ivBack2.setImage(image);
        backOnMain();
        cbOffice.getItems().addAll(db.getOffice());
    }

    public void loadData() throws SQLException, ClassNotFoundException {
        cbNum.getItems().clear();
        cbNum.getItems().addAll(db.getCountPCFromOffice(cbOffice.getValue()));
    }

    public void getItemCBOffice() throws SQLException, ClassNotFoundException {
        int numberPC = cbNum.getValue();
        String office = cbOffice.getValue();

        db.getSoft(numberPC,office);
        ArrayList<String> listSoft = db.getAllSoft(numberPC,office);

            String data = "Софт: " + listSoft +
                    "\nХост: " + DownloadPOE.getHost() +
                    "\nОС: " + DownloadPOE.getOperatingSystem() +
                    "\nВерсия: " + DownloadPOE.getVersion() +
                    "\nЗакреплен(а) за местом: \n" + DownloadPOE.getFIO();

            label.setText(data);

    }

    public void backOnMain(){
        ivBack2.setOnMouseClicked(e ->{
            Stage currentStage = (Stage) ivBack2.getScene().getWindow();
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
