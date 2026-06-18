package com.example.kursach.directoryAction2.editDataItems;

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

public class EditSoftOnWorkstation {
    @FXML
    ComboBox<String> cbEditSoft;
    @FXML
    ComboBox<String> cbEditOffice;
    @FXML
    ComboBox<Integer> cbEditNumPC;

    DB db;
    @FXML
    ImageView ivBack;

    @FXML
    void initialize() throws SQLException, ClassNotFoundException, FileNotFoundException {
        db = new DB();
        cbEditSoft.getItems().addAll(db.getSoftName());
        cbEditOffice.getItems().addAll(db.getOffice());
        Image image = new Image(new FileInputStream("src/main/resources/drawable/back.png"));
        ivBack.setImage(image);
        backOnEditData();
    }

    public void backOnEditData(){
        ivBack.setOnMouseClicked(e ->{
            Stage currentStage = (Stage) ivBack.getScene().getWindow();
            currentStage.close();
            FXMLLoader wwwLoader = new FXMLLoader(App.class.getResource("fxml/directoryAction/editData.fxml"));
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
            stage.setWidth(420);
            stage.setHeight(280);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        });
    }
    @FXML
    public void getNumPCForOffice() throws SQLException, ClassNotFoundException {
        cbEditNumPC.getItems().clear();
        String office = cbEditOffice.getValue();
        cbEditNumPC.getItems().addAll(db.getCountPCFromOffice(office));
    }

    @FXML
    public void editSoftOnPC() throws SQLException, ClassNotFoundException {
        String softName = cbEditSoft.getValue();
        String office = cbEditOffice.getValue();
        int numPC = cbEditNumPC.getValue();

        db.editSoftForPC(softName,office,numPC);
    }

}
