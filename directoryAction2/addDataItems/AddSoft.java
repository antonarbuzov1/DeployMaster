package com.example.kursach.directoryAction2.addDataItems;

import com.example.kursach.App;
import com.example.kursach.DB;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

public class AddSoft {
    @FXML
    TextField tfName;
    @FXML
    TextField tfDescription;
    @FXML
    TextField tfLicenseKey;
    @FXML
    Button btWrite;

    DB db;

    @FXML
    ImageView ivBack;

    @FXML
    void initialize() throws FileNotFoundException {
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
    private void addSoft() throws SQLException, ClassNotFoundException {
        String name = tfName.getText().trim();
        String description = tfDescription.getText().trim();
        String licKey = tfLicenseKey.getText().trim();

        db.insertAddSoft(name,description,licKey);
    }


}
