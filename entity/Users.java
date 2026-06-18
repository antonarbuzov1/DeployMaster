package com.example.kursach.entity;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Users {
    static int UserID;
    private static String FIO;
    private static int roleID;

    public Users(int UserID,String FIO, int roleID) {
        this.UserID = UserID;
        this.FIO = FIO;
        this.roleID = roleID;
    }

    public static int getUserID() {
        return UserID;
    }

    public static String getFIO() {
        return FIO;
    }

    public static boolean isAdmin() {
        return roleID == 2;
    }

    public static boolean isEmployee() {
        return roleID == 1;
    }
}
