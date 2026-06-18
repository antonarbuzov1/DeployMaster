package com.example.kursach.table;

import javafx.beans.property.SimpleStringProperty;

public class TableData {
    private final SimpleStringProperty nameSoft;
    private final SimpleStringProperty description;
    private final SimpleStringProperty licenseKey;
    private final SimpleStringProperty count;

    public TableData(String nameSoft, String description, String licenseKey, String count) {
        this.nameSoft = new SimpleStringProperty(nameSoft);
        this.description = new SimpleStringProperty(description);
        this.licenseKey = new SimpleStringProperty(licenseKey);
        this.count = new SimpleStringProperty(count);
    }

    public String getNameSoft() {
        return nameSoft.get();
    }

    public void setNameSoft(String nameSoft) {
        this.nameSoft.set(nameSoft);
    }

    public SimpleStringProperty nameSoftProperty() {
        return nameSoft;
    }

    public String getDescription() {
        return description.get();
    }

    public String getLicenseKey() {
        return licenseKey.get();
    }

    public String getCount() {
        return count.get();  // Ваш новый метод
    }

    public SimpleStringProperty countProperty() {
        return count;  // Новый метод
    }
}
