package com.example.kursach.entity;

public class RequestsE {
    private int requestID;
    private String FIO;
    private String office;
    private int pcn;
    private String softName;
    public RequestsE(int requestID,String FIO, String office, int pcn,String softName) {
        this.requestID = requestID;
        this.FIO = FIO;
        this.softName = softName;
        this.office = office;
        this.pcn = pcn;
    }

    public int getRequestID() {
        return requestID;
    }

    public String getFIO() {
        return FIO;
    }

    public String getOffice2() {
        return office;
    }

    public int getPcn() {
        return pcn;
    }

    public String getSoftName() {
        return softName;
    }
}
