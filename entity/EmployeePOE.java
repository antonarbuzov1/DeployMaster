package com.example.kursach.entity;

public class EmployeePOE {
    static String office;
    static String pcn;
    static String host;
    static String os;
    static String version;

    public EmployeePOE(String office, String pcn, String host, String os, String version) {
        this.office = office;
        this.pcn = pcn;
        this.host = host;
        this.os = os;
        this.version = version;
    }

    public static String getOffice2() {
        return office;
    }

    public static String getPcn2() {
        return pcn;
    }

    public static String getHost2() {
        return host;
    }

    public static String getOs2() {
        return os;
    }

    public static String getVersion2() {
        return version;
    }

}
