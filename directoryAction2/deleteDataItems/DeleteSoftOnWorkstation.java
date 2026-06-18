package com.example.kursach.directoryAction2.deleteDataItems;

import com.example.kursach.App;
import com.example.kursach.DB;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

public class DeleteSoftOnWorkstation {
    @FXML
    ComboBox<String> cbDeleteOffice;

    @FXML
    ComboBox<Integer> cbDeleteNumPC;

    DB db;
    @FXML
    ImageView ivBack;

    @FXML
    void initialize() throws SQLException, ClassNotFoundException, FileNotFoundException {
        db = new DB();
        cbDeleteOffice.getItems().addAll(db.getOffice());
        Image image = new Image(new FileInputStream("src/main/resources/drawable/back.png"));
        ivBack.setImage(image);
        backOnDeleteData();
    }

    public void backOnDeleteData(){
        ivBack.setOnMouseClicked(e ->{
            Stage currentStage = (Stage) ivBack.getScene().getWindow();
            currentStage.close();
            FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/directoryAction/deleteData.fxml"));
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
            stage.setWidth(470);
            stage.setHeight(280);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        });
    }


    @FXML
    public void getNumPCFromOffice() throws SQLException, ClassNotFoundException {
        cbDeleteNumPC.getItems().clear();
        cbDeleteNumPC.getItems().addAll(db.getCountPCFromOffice(cbDeleteOffice.getValue()));

    }

    @FXML
    public void deleteSoftOnWorkstation() throws SQLException, ClassNotFoundException {
        String office = cbDeleteOffice.getValue();
        int numPC = cbDeleteNumPC.getValue();

        db.deleteSoftOnWorkstation(office,numPC);
    }

}
