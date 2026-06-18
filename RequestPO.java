package com.example.kursach;

import com.example.kursach.entity.RequestsE;
import com.example.kursach.entity.Users;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class RequestPO {
    @FXML
    ComboBox<String> cbRequestSoft;
    @FXML
    ComboBox<String> cbRequestOffice;

   // @FXML
   // ListView<String> listRequests;
    @FXML
    ComboBox<Integer> cbRequestNumPC;
    @FXML
    ComboBox<Integer> comboBoxRequestID;
    DB db;
    @FXML
    ImageView ivBack;

    @FXML
    Label label;

    @FXML
    void initialize() throws SQLException, ClassNotFoundException, FileNotFoundException {
        Image image = new Image(new FileInputStream("src/main/resources/drawable/back.png"));
        db = new DB();
        cbRequestOffice.getItems().addAll(db.getOffice());
        ivBack.setImage(image);
        backOnMain();
    }



    @FXML
    public void getNumPCWhereNotHaveSoft() throws SQLException, ClassNotFoundException {
        String office = cbRequestOffice.getValue();
        cbRequestNumPC.getItems().clear();
        cbRequestNumPC.getItems().addAll(db.getCountPCFromOffice(office));

    }

    @FXML
    public void getSoftNotPC() throws SQLException, ClassNotFoundException {
        cbRequestSoft.getItems().clear();
        if (!cbRequestNumPC.getItems().isEmpty()){
            int npc = cbRequestNumPC.getValue();
        String office = cbRequestOffice.getValue();
        cbRequestSoft.getItems().addAll(db.getSoftWhereHaveNotPC(npc, office));
    }
    }

    @FXML
    public void insertRequest() throws SQLException, ClassNotFoundException {
        String softName = cbRequestSoft.getValue();
        String office = cbRequestOffice.getValue();
        int npc = cbRequestNumPC.getValue();

        db.insertRequest(Users.getUserID(), softName);
        db.insertInInstallationBeforeRequest(office, npc, softName);


       label.setText("Номер заявки: " + db.getReqIDOnRequest(npc,office));
    }

    public void backOnMain(){
        ivBack.setOnMouseClicked(e ->{
            Stage currentStage = (Stage) ivBack.getScene().getWindow();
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
            stage.setTitle("Основная");
            stage.setWidth(645);
            stage.setHeight(520);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        });
    }

}