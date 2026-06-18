package com.example.kursach;

import com.example.kursach.table.TableData;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class ReportPO {
    DB db;
    ObservableList<TableData> data = FXCollections.observableArrayList();
    @FXML
    TableView<TableData> tableReport;

    TableColumn<TableData, String> nameSoft;
    TableColumn<TableData,String> descriptionSoft;
    TableColumn<TableData,String> licenseKey;
    TableColumn<TableData,String> countUse;

    TableData tableData;
    @FXML
    ImageView ivBack6;

    Image image = new Image(new FileInputStream("src/main/resources/drawable/back.png"));

    public ReportPO() throws FileNotFoundException {
    }

    @FXML
    void initialize() throws SQLException, ClassNotFoundException {
        db = new DB();
        ivBack6.setImage(image);
        backOnMain();

        ArrayList<String> data1 = db.getSoftName();
        ArrayList<String> data2 = db.getSoftDescription();
        ArrayList<String> data3 = db.getSoftLicenseKey();
        ArrayList<Integer> data4 = new ArrayList<>(); // Инициализируйте как список

        for (String softName : data1) {
            // Получаем количество для каждого ПО
            ArrayList<Integer> softCount = db.getSoftCount(softName);
            data4.addAll(softCount); // Добавляем все значения в список
        }

        nameSoft = new TableColumn<>("Название ПО");
        nameSoft.setCellValueFactory(new PropertyValueFactory<>("nameSoft"));

        descriptionSoft = new TableColumn<>("Описание ПО");
        descriptionSoft.setCellValueFactory(new PropertyValueFactory<>("description"));

        licenseKey = new TableColumn<>("Лицензионный ключ");
        licenseKey.setCellValueFactory(new PropertyValueFactory<>("licenseKey"));

        countUse = new TableColumn<>("Количество использований");
        countUse.setCellValueFactory(new PropertyValueFactory<>("count"));

        nameSoft.setPrefWidth(138.0);
        descriptionSoft.setPrefWidth(164.0);
        licenseKey.setPrefWidth(166.0);
        countUse.setPrefWidth(169.0);

        tableReport.getColumns().addAll(nameSoft, descriptionSoft, licenseKey, countUse);
        tableReport.setItems(data);

        for (int i = 0; i < data1.size(); i++) {
            data.add(new TableData(data1.get(i),
                    data2.get(i),
                    data3.get(i),
                    String.valueOf(data4.get(i))));
        }
    }

    public void backOnMain(){
        ivBack6.setOnMouseClicked(e ->{
            Stage currentStage = (Stage) ivBack6.getScene().getWindow();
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
