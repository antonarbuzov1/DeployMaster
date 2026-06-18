package com.example.kursach;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Directory {
    @FXML
    ImageView ivBack7;
    @FXML
    Button btAdd;
    @FXML
    Button btEdit;
    @FXML
    Button btDelete;

    Image image = new Image(new FileInputStream("src/main/resources/drawable/back.png"));

    public Directory() throws FileNotFoundException {
    }

    @FXML
    void initialize() {
        ivBack7.setImage(image);
        backOnMain();
    }



    public void backOnMain(){
        ivBack7.setOnMouseClicked(e ->{
            Stage currentStage = (Stage) ivBack7.getScene().getWindow();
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
            stage.setWidth(645);
            stage.setHeight(520);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        });
    }

    //1
    @FXML
    public void inAddData() throws IOException {
        Stage currentStage = (Stage) btAdd.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/directoryAction/addData.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Добавление данных");
        stage.setWidth(430);
        stage.setHeight(360);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    //2
    @FXML
    public void inEditData() throws IOException {
        Stage currentStage = (Stage) btEdit.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/directoryAction/editData.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("ПО");
        stage.setWidth(420);
        stage.setHeight(270);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    //3
    @FXML
    public void inDeleteData() throws IOException {
        Stage currentStage = (Stage) btDelete.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/directoryAction/deleteData.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("ПО");
        stage.setWidth(470);
        stage.setHeight(280);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
}
