package com.example.kursach;

import com.example.kursach.entity.EmployeePOE;
import com.example.kursach.entity.Users;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class EmployeePO {
    @FXML
    Label POSotr;

    @FXML
    ComboBox<String> cbFIO;

    @FXML
    ImageView ivBack4;
    DB db;

    Image image = new Image(new FileInputStream("src/main/resources/drawable/back.png"));

    public EmployeePO() throws FileNotFoundException {
    }

    @FXML
    void initialize() throws SQLException, ClassNotFoundException {
        db = new DB();
        loadDataFIO();
        ivBack4.setImage(image);
        backOnMain();
    }

    private void loadDataFIO() throws SQLException, ClassNotFoundException {
        ArrayList<String> fioList = db.getFIO();
        cbFIO.getItems().addAll(fioList);
    }

    public void getInfoForFIO() throws SQLException, ClassNotFoundException {
        String FIO = cbFIO.getValue();
        int id = cbFIO.getSelectionModel().getSelectedIndex() + 1;
        if (Users.isEmployee()) {
            if (id == Users.getUserID()) {
                db.getYourData(Users.getUserID());
                setDataOnPOSotr();
            } else {
                POSotr.setText("Вы не можете смотреть чужие данные. \nПричина:\nВы не обладаете правами администратора.");
            }
        } else if (Users.isAdmin()) {
            db.getFIOInfo(FIO);
            setDataOnPOSotr();
        }
    }

    //вынос дублирующего кода
    public void setDataOnPOSotr() throws SQLException, ClassNotFoundException {
        ArrayList<String> softs = db.getAllSoftForFIO(cbFIO.getValue());
        String data = "Кабинет: " + EmployeePOE.getOffice2() +
                "\nНомер компьютера: " + EmployeePOE.getPcn2() +
                "\nХост: " + EmployeePOE.getHost2() +
                "\nОС: " + EmployeePOE.getOs2() +
                "\nПО: " + softs +
                "\nВерсия: " + EmployeePOE.getVersion2();

        POSotr.setText(data);
    }


    public void backOnMain() {
        ivBack4.setOnMouseClicked(e -> {
            Stage currentStage = (Stage) ivBack4.getScene().getWindow();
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
            stage.setTitle("Основная");
            stage.getIcons().add(image);
            stage.setWidth(645);
            stage.setHeight(520);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        });
    }
}
