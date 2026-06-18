package com.example.kursach.logAndReg;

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
import java.util.ArrayList;

public class Registration {
    @FXML
    TextField fio;
    @FXML
    TextField login;
    @FXML
    TextField pass;
    @FXML
    Button btReg2;
    @FXML
    ImageView ivBack;
    @FXML
    DB db;

    Image image = new Image(new FileInputStream("src/main/resources/drawable/back.png"));

    public Registration() throws FileNotFoundException {
    }

    @FXML
    public void initialize() throws SQLException, ClassNotFoundException, IOException {
        db = new DB();
        ivBack.setImage(image);
        backOnLogin();
    }

    public void backOnLogin() {
        ivBack.setOnMouseClicked(e -> {
            Stage currentStage = (Stage) ivBack.getScene().getWindow();
            currentStage.close();

            FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/login.fxml"));
            Stage stage = new Stage();
            Scene scene = null;
            try {
                scene = new Scene(wwwLoader.load(), 320, 240);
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
            stage.setTitle("Логин");
            stage.setWidth(600);
            stage.setHeight(450);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        });
    }

    public void registration() throws SQLException, ClassNotFoundException, IOException {
        String FIO = fio.getText().trim();
        String Login = login.getText().trim();
        String Password = pass.getText().trim();
        ArrayList<String> logins = db.getLogins();

        boolean loginExists = false;

        for (int i = 0; i < logins.size(); i++) {
            if (Login.equals(logins.get(i))) {
                loginExists = true;
                System.out.println("Такой логин уже существует");
                break;
            }
        }

        if (!loginExists) {

            db.insertUsers(FIO, Password, Login);

            Stage currentStage = (Stage) ivBack.getScene().getWindow();
            currentStage.close();
            FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/login.fxml"));
            Stage stage = new Stage();
            Scene scene = null;
            try {
                scene = new Scene(wwwLoader.load(), 320, 240);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }

            Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
            stage.getIcons().add(image);
            stage.setTitle("Авторизация");
            stage.setWidth(600);
            stage.setHeight(450);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        }
    }
}
