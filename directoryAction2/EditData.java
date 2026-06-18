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

public class EditData {
    @FXML
    Button btEditVersion;
    @FXML
    Button btEditSoftOnWorkstation;
    @FXML
    Button btEditRole;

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
    public void inEditVersion() throws IOException {
        Stage currentStage = (Stage) btEditVersion.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/editDataItems/editVersion.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Редактирование версии");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(490);
        stage.setHeight(190);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    //2
    @FXML
    public void inEditSoftOnWorkstation() throws IOException {
        Stage currentStage = (Stage) btEditSoftOnWorkstation.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/editDataItems/editSoftOnWorkstation.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Редактирование ПО на рабочем месте");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(500);
        stage.setHeight(235);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    //3
    @FXML
    public void inEditRole() throws IOException {
        Stage currentStage = (Stage) btEditRole.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/editDataItems/editRole.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Редактирование роли пользователя");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(500);
        stage.setHeight(215);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
}
