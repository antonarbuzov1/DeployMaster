package com.example.kursach.entity;

public class DownloadPOE {
    static String host;
    static String operatingSystem;
    static String version;
    static String FIO;


    public DownloadPOE(String host, String operatingSystem, String version, String FIO) {
        this.host = host;
        this.operatingSystem = operatingSystem;
        this.version = version;
        this.FIO = FIO;
    }

    public static String getHost() {
        return host;
    }

    public static String getOperatingSystem() {
        return operatingSystem;
    }

    public static String getVersion() {
        return version;
    }

    public static String getFIO() {
        return FIO;
    }
}
