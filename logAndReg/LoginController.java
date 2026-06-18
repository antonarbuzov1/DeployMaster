package com.example.kursach.logAndReg;

import com.example.kursach.App;
import com.example.kursach.DB;
import com.example.kursach.entity.Users;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

public class LoginController {
    @FXML
    TextField login;
    @FXML
    PasswordField password;
    @FXML
    Button logBut;
    @FXML
    Button regBut;

    @FXML
    ImageView ivLogo;


    DB db = null;

    Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));

    public LoginController() throws FileNotFoundException {
    }

    @FXML
    void initialize() {
        ivLogo.setImage(image);
        db = new DB();

    }

    @FXML
    public void logInSystem(){
        try {
            if (!login.getText().trim().isEmpty() && !password.getText().trim().isEmpty()) {
                String logine = login.getText().trim();
                String pwd = password.getText().trim();

                Users users = db.getUser(logine,pwd);
                if (users != null) {

                    if (Users.isAdmin() || Users.isEmployee()) {
                        Stage currentStage = (Stage) logBut.getScene().getWindow();
                        currentStage.close();
                        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/main.fxml"));
                        Stage stage = new Stage();
                        Scene scene = new Scene(wwwLoader.load(), 645, 500);
                        stage.setTitle("Основная");
                        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
                        stage.getIcons().add(image);
                        stage.setWidth(645);
                        stage.setHeight(520);
                        stage.setResizable(false);
                        stage.setScene(scene);
                        stage.show();

                    }
                } else {
                    System.out.println("Пользователь не найден. Проверьте логин и пароль.");
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void goRegistration() throws IOException {
        Stage currentStage = (Stage) logBut.getScene().getWindow();
        currentStage.close();
        FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/registration.fxml"));
        Stage stage = new Stage();
        Scene scene = new Scene(wwwLoader.load(), 600, 400);
        stage.setTitle("Регистрация");
        Image image = new Image(new FileInputStream("src/main/resources/drawable/logo.png"));
        stage.getIcons().add(image);
        stage.setWidth(600);
        stage.setHeight(450);
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

}
