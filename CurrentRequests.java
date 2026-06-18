package com.example.kursach;

import com.example.kursach.entity.RequestsE;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CurrentRequests {
    @FXML
    private ListView<String> listviewRequest;

    @FXML
    private ImageView ivBack;

    @FXML
    private Button btnConfirm; // Кнопка подтверждения
    @FXML
    private Button btnCancel;  // Кнопка отмены

    private DB db;

    @FXML
    void initialize() throws FileNotFoundException {
        db = new DB();

        Image image = new Image(new FileInputStream("src/main/resources/drawable/back.png"));
        ivBack.setImage(image);
        backOnMain();

        ObservableList<String> items = FXCollections.observableArrayList();
        listviewRequest.setItems(items);

        loadRequests(items);

        // Добавляем слушатель для изменения выбора
        listviewRequest.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                handleSelectedRequest(newValue);
            }
        });
    }

    private void loadRequests(ObservableList<String> items) {
        items.clear();
        try {
            ArrayList<RequestsE> requestsList = db.getDataRequest();
            HashSet<Integer> addedIds = new HashSet<>();
            HashMap<String, HashSet<Integer>> officeToPcnMap = new HashMap<>();

            for (RequestsE request : requestsList) {
                int requestId = request.getRequestID();
                String office = request.getOffice2();
                int pcn = request.getPcn();

                if (!addedIds.contains(requestId)) {
                    officeToPcnMap.putIfAbsent(office, new HashSet<>());
                    if (!officeToPcnMap.get(office).contains(pcn)) {
                        String item = String.format("ID: %d, \nФИО: %s, \nКабинет: %s, \nНомер ПК: %d, \nПО: %s",
                                requestId, request.getFIO(), office, pcn, request.getSoftName());
                        items.add(item);

                        addedIds.add(requestId);
                        officeToPcnMap.get(office).add(pcn);
                    }
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void handleSelectedRequest(String selectedItem) {
        // Извлекаем ID запроса из выбранного элемента
        int idReq = Integer.parseInt(selectedItem.split(",")[0].split(":")[1].trim());

        // Устанавливаем действия для кнопок подтверждения и отмены
        btnConfirm.setOnAction(event -> {
            try {
                confirmRequest(idReq);
            } catch (SQLException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        });

        btnCancel.setOnAction(event -> {
            try {
                cancelRequest(idReq);
            } catch (SQLException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        });
    }

    @FXML
    private void confirmRequest(int idReq) throws SQLException, ClassNotFoundException {
        RequestsE selectedRequest = getSelectedRequest(idReq);

        if (selectedRequest != null) {
            int npc = selectedRequest.getPcn();
            String office = selectedRequest.getOffice2();

            db.updateInstallationStatusOnConfirm(idReq, npc, office);
            db.updateRequestStatusOnConfirm(idReq);

            ObservableList<String> items = listviewRequest.getItems();
            loadRequests(items);
        } else {
            System.out.println("Запрос не найден для ID: " + idReq);
        }
    }

    @FXML
    private void cancelRequest(int idReq) throws SQLException, ClassNotFoundException {
        RequestsE selectedRequest = getSelectedRequest(idReq);

        if (selectedRequest != null) {
            int npc = selectedRequest.getPcn();
            String office = selectedRequest.getOffice2();

            db.updateStatusRequestOnCancel(idReq);
            db.updateInstallationOnCancel(idReq, npc, office);

            ObservableList<String> items = listviewRequest.getItems();
            loadRequests(items);
        } else {
            System.out.println("Запрос не найден для ID: " + idReq);
        }
    }

    private RequestsE getSelectedRequest(int idReq) {
        try {
            ArrayList<RequestsE> requestsList = db.getDataRequest();
            for (RequestsE request : requestsList) {
                if (request.getRequestID() == idReq) {
                    return request;
                }
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void backOnMain() {
        ivBack.setOnMouseClicked(e -> {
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
