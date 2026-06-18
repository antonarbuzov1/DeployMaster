package com.example.kursach.directoryAction2;

import com.example.kursach.App;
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

public class DeleteData {
    @FXML
    Button btDeleteSoftOnWorkstation;
    @FXML
    Button btDeleteWorkstation;
    @FXML
    Button btDeleteUser;

    @FXML
    ImageView ivBack;

    @FXML
    void initialize() throws IOException {
        Image image = new Image(new FileInputStream("src/main/resources/drawable/back.png"));
        ivBack.setImage(image);
        backOnDirectory();
    }

    public void backOnDirectory(){
        ivBack.setOnMouseClicked(e ->{
            Stage currentStage = (Stage) ivBack.getScene().getWindow();
            currentStage.close();
            FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/directory.fxml"));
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
            stage.setWidth(405);
            stage.setHeight(330);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        });
    }

//1
    @FXML
    public void inDeleteUserForWorkstation() throws IOException {
        Stage currentStage = (Stage) btDeleteSoftOnWorkstation.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/deleteDataItems/deleteSoftOnWorkstation.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Удаление ПО с рабочего места");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(490);
        stage.setHeight(210);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    //2
    @FXML
    public void inDeleteWorkstation() throws IOException {
        Stage currentStage = (Stage) btDeleteWorkstation.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/deleteDataItems/deleteWorkstation.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Удаление рабочего места");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(470);
        stage.setHeight(210);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    //3
    @FXML
    public void inDeleteUser() throws IOException {
        Stage currentStage = (Stage) btDeleteUser.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/deleteDataItems/deleteUser.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Удаление пользователя");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(340);
        stage.setHeight(200);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
}
