package com.example.kursach.directoryAction2.addDataItems;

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
import java.util.ArrayList;

public class AddUserForWorkstation {
    @FXML
    ComboBox<Integer> cbWorksUser;
    @FXML
    ComboBox<String> cbUsersWork;
    @FXML
    ComboBox<String> cbOfficeUFW;
    DB db;
    @FXML
    ImageView ivBack;

    @FXML
    void initialize() throws SQLException, ClassNotFoundException, FileNotFoundException {
        db = new DB();
        loadData();
        checkNumPC();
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



    public void loadData() throws SQLException, ClassNotFoundException {
        ArrayList<String> users = db.getFIOWhereNotHaveWorkstation();
        cbUsersWork.getItems().addAll(users);
        ArrayList<String> office = db.getOffice();
        cbOfficeUFW.getItems().addAll(office);
    }
    @FXML
    public void insertAddWU() throws SQLException, ClassNotFoundException {
        String user = cbUsersWork.getValue();
        String office = cbOfficeUFW.getValue();
        int numPC = cbWorksUser.getValue();

        db.insertAddWU(user,numPC,office);
    }

    public void checkNumPC() throws SQLException, ClassNotFoundException {
        String office = cbOfficeUFW.getValue();
        ArrayList<Integer> works = db.getNumPCFromOffice(office);
        cbWorksUser.getItems().addAll(works);

    }

}
