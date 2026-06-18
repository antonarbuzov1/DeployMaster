package com.example.kursach.directoryAction2;

import com.example.kursach.App;
import com.example.kursach.DB;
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
import java.sql.SQLException;

public class AddData {
    @FXML
    Button btInAddSoft;
    @FXML
    Button btAddVersion;
    @FXML
    Button btAddWorkstation;
    @FXML
    Button btAddOffice;
    @FXML
    Button btAddUserForWorkstation;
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
    public void inAddSoft() throws IOException {
        Stage currentStage = (Stage) btInAddSoft.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/addDataItems/addSoft.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Добавление ПО");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(430);
        stage.setHeight(270);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    //2
    @FXML
    public void inAddVersion() throws IOException {
        Stage currentStage = (Stage) btAddVersion.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/addDataItems/addVersion.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Добавление версии");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(430);
        stage.setHeight(260);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

//3

    @FXML
    public void inAddWorkstation() throws IOException {
        Stage currentStage = (Stage) btAddWorkstation.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/addDataItems/addWorkstation.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Добавление рабочего места");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(620);
        stage.setHeight(235);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    //4
    @FXML
    public void inAddOffice() throws IOException {
        Stage currentStage = (Stage) btAddOffice.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/addDataItems/addOffice.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Добавление кабинета");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(350);
        stage.setHeight(200);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    //5

    @FXML
    public void inAddUserForWorkstation() throws IOException {
        Stage currentStage = (Stage) btAddUserForWorkstation.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/addDataItems/addUserForWorkstation.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Добавление пользователя к рабочему месту");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(520);
        stage.setHeight(260);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

}
