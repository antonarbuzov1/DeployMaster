package com.example.kursach;

import com.example.kursach.entity.Users;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Main {
    @FXML
    Label welcome;

    @FXML
    Button btPO;

    @FXML
    Button btFIOPO;

    @FXML
    Button btRecording;

    @FXML
    Button btReport;

    @FXML
    Button btDirectory;
    @FXML
    Button btRequest;

    @FXML
    Button btCurrentRequests;

    @FXML
    ImageView ivLogo2 = null;
    @FXML
    ImageView ivBack3 = null;
    Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
    Image image2 = new Image(new FileInputStream("src/main/resources/drawable/back.png"));


    public Main() throws FileNotFoundException {

    }

    @FXML
    void initialize() {

        if (Users.isAdmin()) {
            String admin = "администратор";
            String FIO = "Добро пожаловать, " + admin + " " + Users.getFIO();
            welcome.setText(FIO);
        } else if (Users.isEmployee()){
            String employee = "сотрудник";
            String FIO = "Добро пожаловать, " + employee + " " + Users.getFIO();
            welcome.setText(FIO);
        }
        ivLogo2.setImage(image);
        ivBack3.setImage(image2);
        backOnLogin();
    }
//1
    @FXML
    public void inDownloadPO() throws IOException {
        Stage currentStage = (Stage) btPO.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/downloadPO.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 600, 440);
        stage.setTitle("Установленное ПО");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(600);
        stage.setHeight(440);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
//2
    @FXML
    public void inInfoForFIO() throws IOException {
        Stage currentStage = (Stage) btFIOPO.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/employeePO.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 430);
        stage.setTitle("ПО по ФИО");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(615);
        stage.setHeight(430);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    //3
    @FXML
    public void inRecording() throws IOException {
        if (Users.isAdmin()) {
            Stage currentStage = (Stage) btRecording.getScene().getWindow();
            currentStage.close();
            FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/recordingPO.fxml"));
            Stage stage = new Stage();
            Scene scene = new Scene(wwwLoader.load(), 615, 550);
            stage.setTitle("Запись ПО");
            Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
            stage.getIcons().add(image);
            stage.setWidth(730);
            stage.setHeight(250);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        } else {
            System.out.println("Вы не обладаете правами администратора");
        }
    }

    //4
    @FXML
    public void inReport() throws IOException {
        Stage currentStage = (Stage) btReport.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/reportPO.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Отчет");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(760);
        stage.setHeight(556);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    //5 заявка
    @FXML
    public void inRequest() throws IOException {
        Stage currentStage = (Stage) btRequest.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/requestPO.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 615, 550);
        stage.setTitle("Заявка");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(620);
        stage.setHeight(300);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    //6 справочник
    @FXML
    public void inDirectory() throws IOException {
        if (Users.isAdmin()) {
            Stage currentStage = (Stage) btDirectory.getScene().getWindow();
            currentStage.close();
            FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/directory.fxml"));
            Stage stage = new Stage();
            Scene scene = new Scene(wwwLoader.load(), 615, 550);
            stage.setTitle("Справочник");
            Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
            stage.getIcons().add(image);
            stage.setWidth(405);
            stage.setHeight(330);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        } else {
            System.out.println("Вы не обладаете правами администратора");
        }
    }

    //в текущие заявки
    @FXML
    public void inCurrentRequests() throws IOException {
            Stage currentStage = (Stage) btCurrentRequests.getScene().getWindow();
            currentStage.close();
            FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/currentRequests.fxml"));
            Stage stage = new Stage();
            Scene scene = new Scene(wwwLoader.load(), 615, 550);
            stage.setTitle("Справочник");
            Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
            stage.getIcons().add(image);
            stage.setWidth(620);
            stage.setHeight(450);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
    }


//вернуться назад
    public void backOnLogin(){
        ivBack3.setOnMouseClicked(e ->{
            Stage currentStage = (Stage) ivBack3.getScene().getWindow();
            currentStage.close();
            FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/login.fxml"));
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
            stage.setTitle("Авторизация");
            stage.setWidth(600);
            stage.setHeight(450);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        });
    }


}
