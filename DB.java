package com.example.kursach;


import com.example.kursach.entity.EmployeePOE;
import com.example.kursach.entity.DownloadPOE;
import com.example.kursach.entity.RequestsE;
import com.example.kursach.entity.Users;

import java.sql.*;
import java.util.ArrayList;

public class DB {
    private final String HOST = "localhost";
    private final String PORT = "3306";
    private final String DB_NAME = "kursach";
    private final String LOGIN = "root";
    private final String PASS = "";
    private Connection dbConn = null;

    private Connection getDbConnection() throws ClassNotFoundException, SQLException {
        String connStr = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME + "?characterEncoding=UTF8";
        Class.forName("com.mysql.cj.jdbc.Driver");

        try {
            dbConn = DriverManager.getConnection(connStr, LOGIN, PASS);
            if (dbConn != null && !dbConn.isClosed()) {
                System.out.println("Соединение успешно установлено!");
            } else {
                System.out.println("Не удалось установить соединение.");
            }
        } catch (SQLException e) {
            System.err.println("Ошибка подключения к базе данных: " + e.getMessage());
            throw e;
        }

        return dbConn;
    }

    //авторизация пользователя
    public Users getUser(String login, String password) throws SQLException, ClassNotFoundException {
        String sql = "SELECT UserID, FIO, RoleID FROM users WHERE Login = ? AND Password = ?";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setString(1, login);
        statement.setString(2, password);

        ResultSet res = statement.executeQuery();

        if (res.next()) {
            int UserID = res.getInt("UserID");
            String userFIO = res.getString("FIO");
            int userRoleID = res.getInt("RoleID");

            return new Users(UserID, userFIO, userRoleID);
        } else {
            return null; // Пользователь не найден
        }
    }

    //получение информации о рабочем месте по номеру компьютера и кабинету - начало
    public DownloadPOE getSoft(int numberComp, String office2) throws SQLException, ClassNotFoundException {
        String sql = "SELECT w.Hostname as Host,w.OperatingSystem as OS, v.Version as Version, u.FIO as FIO \n" +
                "FROM workstation w\n" +
                "LEFT JOIN installation i ON w.WorkstationID = i.WorkstationID\n" +
                "LEFT JOIN version v ON i.VersionID = v.VersionID\n" +
                "LEFT JOIN software s ON v.SoftwareID = s.SoftwareID\n" +
                "LEFT JOIN users u ON w.UserID = u.UserID\n" +
                "LEFT JOIN office o ON w.OfficeID = o.OfficeID\n" +
                "WHERE w.ComputerNumber = ? \n" +
                "  AND o.Office = ?";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setInt(1, numberComp);
        statement.setString(2, office2);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            String host = res.getString("Host");
            String operatingSystem = res.getString("OS");
            String version = res.getString("Version");
            String FIO = res.getString("FIO");

            return new DownloadPOE(host, operatingSystem, version, FIO);
        }

        return null;
    }

    //получение информации о рабочем месте по номеру компьютера и кабинету - конец
    //получение всего установленного софта на пк - начало
    public ArrayList<String> getAllSoft(int npc, String office) throws SQLException, ClassNotFoundException {
        ArrayList<String> listSofts = new ArrayList<>();
        String sql = "SELECT s.Name as Soft FROM workstation w JOIN installation i ON w.WorkstationID = i.WorkstationID JOIN version v ON i.VersionID = v.VersionID JOIN software s ON v.SoftwareID = s.SoftwareID JOIN users u ON w.UserID = u.UserID JOIN office o ON w.OfficeID = o.OfficeID WHERE w.ComputerNumber = ? AND o.Office = ? AND i.Status = \"Успешно\"";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setInt(1, npc);
        statement.setString(2, office);

        ResultSet res = statement.executeQuery();
        while (res.next()) {
            String soft = res.getString("Soft");
            listSofts.add(soft);
        }
        return listSofts;
    }
    //получение всего установленного софта на пк - конец

    //получение информации о рабочем месте сотрудника по ФИО - начало
    public EmployeePOE getFIOInfo(String FIO) throws SQLException, ClassNotFoundException {
        String sql = "SELECT o.Office as Office, w.ComputerNumber as NK, w.Hostname as Host, w.OperatingSystem as OS, s.Name as Soft, v.Version as Version FROM users u JOIN workstation w ON u.UserID = w.UserID JOIN installation i ON w.WorkstationID = i.WorkstationID JOIN version v on i.VersionID = v.VersionID JOIN software s ON v.SoftwareID = s.SoftwareID join office o ON w.OfficeID = o.OfficeID where FIO = ? ";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setString(1, FIO);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            String office = res.getString("Office");
            String pcn = res.getString("NK");
            String host = res.getString("Host");
            String os = res.getString("OS");
            String version = res.getString("Version");

            return new EmployeePOE(office, pcn, host, os, version);
        }

        return null;
    }

    //получение информации о рабочем месте сотрудника по ФИО - конец
    //получение всего софта по ФИО - начало
    public ArrayList<String> getAllSoftForFIO(String fio) throws SQLException, ClassNotFoundException {
        ArrayList<String> listSofts = new ArrayList<>();
        String sql = "SELECT s.Name as Soft FROM workstation w JOIN installation i ON w.WorkstationID = i.WorkstationID JOIN version v ON i.VersionID = v.VersionID JOIN software s ON v.SoftwareID = s.SoftwareID JOIN users u ON w.UserID = u.UserID JOIN office o ON w.OfficeID = o.OfficeID WHERE u.FIO = ?";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setString(1, fio);

        ResultSet res = statement.executeQuery();
        while (res.next()) {
            String soft = res.getString("Soft");
            listSofts.add(soft);
        }
        return listSofts;
    }
    //получение всего софта по ФИО - конец


    //получение ФИО пользователя из бд
    public ArrayList<String> getFIO() throws SQLException, ClassNotFoundException {
        ArrayList<String> FIOs = new ArrayList<>();
        String sql = "SELECT FIO from users";

        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            FIOs.add(res.getString("FIO"));
        }

        return FIOs;
    }

    //получение названия кабинетов для пункта (а)
    public ArrayList<String> getOffice() throws SQLException, ClassNotFoundException {
        ArrayList<String> names = new ArrayList<>();
        String sql = "SELECT Office from office";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            names.add(res.getString("Office"));
        }

        System.out.println(names);
        return names;
    }

    //получение колличества зарегестрированных пользователей
    public int getCountIdUsers() throws SQLException, ClassNotFoundException {
        String sql = "SELECT count(UserID) as count from users";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        ResultSet res = statement.executeQuery();

        int quantity = 0;

        while (res.next()) {
            quantity = res.getInt("count");
        }

        return quantity + 1;
    }

    //добавление пользоваетелей в бд
    public void insertUsers(String FIO, String password, String login) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO users(UserID,FIO,Password,Login,RoleID) values(?,?,?,?,1)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setInt(1, getCountIdUsers());
        statement.setString(2, FIO);
        statement.setString(3, password);
        statement.setString(4, login);

        statement.execute();
    }

    //методы для записи об установленных ПО в бд - начало
    public void insertRecord(String office, int numPC, String soft) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO installation(InstallationDate,Status,WorkstationID,VersionID) VALUES(CURRENT_DATE, \"Успешно\",(SELECT w.WorkstationID from workstation w JOIN office o ON w.OfficeID = o.OfficeID where o.OfficeID = (SELECT o.OfficeID from office o where o.Office = ?) AND w.ComputerNumber = ?), (SELECT v.VersionID from version v JOIN software s ON v.SoftwareID = s.SoftwareID  WHERE s.SoftwareID = (SELECT s.SoftwareID from software s where s.Name = ?)))";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setString(1, office);
        statement.setInt(2, numPC);
        statement.setString(3, soft);

        statement.execute();
    }

    public ArrayList<Integer> addInCBNumPC(String office) throws SQLException, ClassNotFoundException {
        ArrayList<Integer> getNumPC = new ArrayList<>();
        String sql = "SELECT w.ComputerNumber as npc from workstation w join office o on o.OfficeID = w.OfficeID where w.WorkstationID NOT IN (SELECT i.WorkstationID from installation i) and w.OfficeID = (SELECT o.OfficeID from office o WHERE o.Office = ?)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setString(1, office);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            int numPC = res.getInt("npc");
            getNumPC.add(numPC);
        }

        return getNumPC;
    }

    //методы для записи об установленных ПО в бд - конец
    public ArrayList<String> getFIOWhereNotHaveWorkstation() throws SQLException, ClassNotFoundException {
        ArrayList<String> fioNotWork = new ArrayList<>();
        String sql = "SELECT FIO from users u LEFT JOIN workstation w on w.UserID = u.UserID where w.UserID is null";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            String fio = res.getString("FIO");
            fioNotWork.add(fio);
        }

        return fioNotWork;
    }

    //методы для записи об установленных ПО в бд - конец

    //метод для выборки данных сотрудника где он просматривает только свои данные
    public EmployeePOE getYourData(int UserID) throws SQLException, ClassNotFoundException {
        String sql = "SELECT o.Office as Office, w.ComputerNumber as NK, w.Hostname as Host, w.OperatingSystem as OS, v.Version as Version FROM users u JOIN workstation w ON u.UserID = w.UserID JOIN installation i ON w.WorkstationID = i.WorkstationID JOIN version v on i.VersionID = v.VersionID JOIN software s ON v.SoftwareID = s.SoftwareID join office o ON w.OfficeID = o.OfficeID where u.UserID = ?";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setInt(1, UserID);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            String office = res.getString("Office");
            String pcn = res.getString("NK");
            String host = res.getString("Host");
            String os = res.getString("OS");
            String version = res.getString("Version");

            return new EmployeePOE(office, pcn, host, os, version);
        }

        return null;
    }

    //методы для отчета - начало
    public ArrayList<String> getSoftName() throws SQLException, ClassNotFoundException {
        ArrayList<String> soft = new ArrayList<>();
        String sql = "SELECT Name from software";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            String po = res.getString("Name");

            soft.add(po);

        }

        return soft;
    }

    public ArrayList<String> getSoftDescription() throws SQLException, ClassNotFoundException {
        ArrayList<String> description = new ArrayList<>();
        String sql = "SELECT Description from software";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            String desc = res.getString("Description");

            description.add(desc);

        }

        return description;
    }

    public ArrayList<String> getSoftLicenseKey() throws SQLException, ClassNotFoundException {
        ArrayList<String> licenseKey = new ArrayList<>();
        String sql = "SELECT LicenseKey from software";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            String linc = res.getString("LicenseKey");

            licenseKey.add(linc);

        }

        return licenseKey;
    }

    public ArrayList<Integer> getSoftCount(String soft) throws SQLException, ClassNotFoundException {
        int SoftwareID = getSoftwareIdForCount(soft);
        ArrayList<Integer> count = new ArrayList<>();
        String sql = "SELECT count(i.VersionID) as count from installation i join version v ON i.VersionID = v.VersionID join software s ON v.SoftwareID = s.SoftwareID where s.SoftwareID =? AND i.Status = \"Успешно\"";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setInt(1, SoftwareID);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            int count2 = res.getInt("count");

            count.add(count2);

        }

        return count;
    }

    public int getSoftwareIdForCount(String soft) throws SQLException, ClassNotFoundException {
        String sql = "SELECT SoftwareID from software where Name = ?";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setString(1, soft);

        ResultSet res = statement.executeQuery();

        int id = 0;

        while (res.next()) {
            id = res.getInt("SoftwareID");
        }
        return id;
    }
    //методы для отчета - конец

    //заявка - начало

    //заявка - конец

    //справочники - начало
    //добавление софта - начало
    public void insertAddSoft(String name, String description, String licKey) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO software(Name,Description,LicenseKey) VALUES (?,?,?)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setString(1, name);
        statement.setString(2, description);
        statement.setString(3, licKey);

        statement.execute();
    }

    //добавление софта - конец
    //добавление версии - начало
    public void insertAddVersion(String version, int softwareID) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO version(Version,ReleaseDate,SoftwareID) VALUES (?,CURRENT_DATE,?)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setString(1, version);
        statement.setInt(2, softwareID);

        statement.execute();
    }

    public ArrayList<String> getSoftNameWhereHeHaveNotSoftware() throws SQLException, ClassNotFoundException {
        ArrayList<String> getSoftName = new ArrayList<>();
        String sql = "SELECT s.Name from software s left join version v on s.SoftwareID = v.SoftwareID where v.SoftwareID is null";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            String soft = res.getString("Name");
            getSoftName.add(soft);
        }

        return getSoftName;
    }

    //добавление версии - конец
    //добавление кабинетов - начало
    public void insertAddOffice(String office) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO office(office) VALUES(?)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setString(1, office);

        statement.execute();
    }

    //добавление кабинетов - конец
    //добавление рабочего места - начало
    public void insertAddWorkstation(String host, String OS, int numPC, String office) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO workstation(Hostname,OperatingSystem,ComputerNumber,OfficeID,UserID) VALUES(?,?,?, (SELECT OfficeID from office where Office = ?) ,null)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setString(1, host);
        statement.setString(2, OS);
        statement.setInt(3, numPC);
        statement.setString(4, office);

        statement.execute();
    }

    //добавление рабочего места - конец
    //добавление пользователя к месту где нету сотрудника - начало
    public void insertAddWU(String FIO, int numPC, String office) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE workstation w SET UserID = (SELECT UserID from users where FIO = ?) WHERE w.WorkstationID = (SELECT w.WorkstationID from workstation w join office o where w.ComputerNumber = ? and o.OfficeID = (SELECT o.OfficeID from office o where o.Office = ?)) AND UserID IS NULL";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setString(1, FIO);
        statement.setInt(2, numPC);
        statement.setString(3, office);

        statement.execute();
    }

    public ArrayList<Integer> getNumPCFromOffice(String office) throws SQLException, ClassNotFoundException {
        ArrayList<Integer> numPC = new ArrayList<>();
        String sql = "select w.ComputerNumber as npc from workstation w where w.OfficeID = (SELECT o.OfficeID from office o where o.Office = ?) AND w.UserID is null";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setString(1, office);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            int npc = res.getInt("npc");
            numPC.add(npc);
        }

        return numPC;
    }
    //добавление пользователя к месту где нету сотрудника - конец

    //редактирование версии  - начало
    public void editVersion(String version, String softName) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE version v SET v.Version = ? WHERE v.SoftwareID = (SELECT s.SoftwareID from software s where Name = ?)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setString(1, version);
        statement.setString(2, softName);

        statement.execute();
    }

    //редактирование версии  - конец
    //редактирование роли - начало
    public void editRole(int RoleID, String FIO) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE users u SET u.RoleID = ? where u.FIO = ?";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setInt(1, RoleID);
        statement.setString(2, FIO);

        statement.execute();
    }

    //редактирование роли - конец
    //редактирование ПО на рабочем месте - начало
    public void editSoftForPC(String softName, String office, int numPC) throws SQLException, ClassNotFoundException {
        String sql = "update installation i join workstation w on i.WorkstationID = w.WorkstationID set i.VersionID = (SELECT v.VersionID from version v join software s on v.SoftwareID = s.SoftwareID where s.Name = ?) where w.WorkstationID = (SELECT w.WorkstationID from workstation w where w.OfficeID = (SELECT o.OfficeID from office o where o.Office = ? and w.ComputerNumber = ?))";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setString(1, softName);
        statement.setString(2, office);
        statement.setInt(3, numPC);

        statement.execute();
    }

    public ArrayList<Integer> getCountPCFromOffice(String office) throws SQLException, ClassNotFoundException {
        ArrayList<Integer> numPCList = new ArrayList<>();
        String sql = "SELECT w.ComputerNumber as npc from workstation w join office o on w.OfficeID = o.OfficeID where o.Office = ?";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setString(1, office);

        ResultSet res = statement.executeQuery();
        while (res.next()) {
            numPCList.add(res.getInt("npc"));
        }
        return numPCList;
    }
    //редактирование ПО на рабочем месте - конец

    //удаление пользователя - начало
    public void deleteUserIDFromWorkstation(String FIO) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE workstation w SET w.UserID = null where w.UserID = (SELECT UserID from users where FIO = ?)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setString(1, FIO);

        statement.execute();
    }

    public void deleteUser(String FIO) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM users WHERE FIO = ?";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setString(1, FIO);

        statement.execute();
    }
    //удаление пользователя - конец


    //удаление фоста с рабочего места - начало
    public void deleteSoftOnWorkstation(String Office, int numPC) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM installation WHERE InstallationID = (SELECT i.InstallationID  FROM installation i JOIN workstation w ON i.WorkstationID = w.WorkstationID  WHERE w.OfficeID = (SELECT o.OfficeID FROM office o WHERE o.Office = ?) AND w.ComputerNumber = ?)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setString(1, Office);
        statement.setInt(2, numPC);

        statement.execute();
    }

    //удаление фоста с рабочего места - конец
    //удаление рабочего места - начало
    public void updateInstallationFromWorkstation(String office, int numPC) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE installation i JOIN workstation w on i.WorkstationID = w.WorkstationID SET i.WorkstationID = null where w.WorkstationID = (SELECT w.WorkstationID from workstation w join office o on o.OfficeID = w.OfficeID where o.OfficeID = (SELECT o.OfficeID from office o where o.Office = ?) and w.ComputerNumber = ?)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setString(1, office);
        statement.setInt(2, numPC);

        statement.execute();
    }

    public void deleteWorkstation(String office, int numPC) throws SQLException, ClassNotFoundException {
        String sql = "DELETE from workstation where WorkstationID = (SELECT w.WorkstationID from workstation w join office o on o.OfficeID = w.OfficeID where o.OfficeID = (SELECT o.OfficeID from office o where o.Office = ?) and w.ComputerNumber = ?)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setString(1, office);
        statement.setInt(2, numPC);

        statement.execute();
    }

    //удаление рабочего места - конец
    //справочники - конец


    // заявка - начало
    //вставка в заявки
    public void insertRequest(int userID, String softName) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO request(RequestDate, Status, UserID) VALUES(CURRENT_DATE, ?, ?)";
        try (PreparedStatement statement = getDbConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, "В процессе");
            statement.setInt(2, userID);
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    int lastRequestId = generatedKeys.getInt(1);
                    insertRequestItem(lastRequestId, softName);
                }
            }
        }
    }

    public void insertRequestItem(int requestID, String softName) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO requestitem(RequestID, VersionID) VALUES (?, (SELECT v.VersionID FROM version v JOIN software s ON v.SoftwareID = s.SoftwareID WHERE s.Name = ?))";
        try (PreparedStatement statement = getDbConnection().prepareStatement(sql)) {
            statement.setInt(1, requestID);
            statement.setString(2, softName);
            statement.executeUpdate();
        }
    }

    //вставка в installation после заявок - начало
    public void insertInInstallationBeforeRequest(String office, int pcn, String soft) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO installation(InstallationDate,Status,WorkstationID,VersionID) VALUES(CURRENT_DATE, \"В процессе\", (SELECT w.WorkstationID FROM workstation w WHERE w.OfficeID = (SELECT o.OfficeID FROM office o WHERE o.Office = ?) AND w.ComputerNumber = ?), (SELECT v.VersionID FROM version v WHERE v.SoftwareID = (SELECT s.SoftwareID from software s WHERE s.Name = ?)))";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setString(1, office);
        statement.setInt(2, pcn);
        statement.setString(3, soft);

        statement.execute();
    }
    //вставка в installation после заявок - конец

    //получение заявок - начало
    public ArrayList<RequestsE> getDataRequest() throws SQLException, ClassNotFoundException {
        ArrayList<RequestsE> requestsList = new ArrayList<>();

        String sql = "SELECT r.RequestID as reqid,o.Office as office, w.ComputerNumber as npc, s.Name as soft, u.FIO as fio FROM workstation w\n" +
                "                                    JOIN installation i ON i.WorkstationID = w.WorkstationID\n" +
                "                                    JOIN version v ON v.VersionID = i.VersionID\n" +
                "                                    JOIN software s ON s.SoftwareID = v.SoftwareID\n" +
                "                                    JOIN requestitem re ON re.VersionID = v.VersionID\n" +
                "                                    JOIN request r ON r.RequestID = re.RequestID\n" +
                "                                    JOIN users u ON u.UserID = r.UserID\n" +
                "                                    JOIN office o ON w.OfficeID = o.OfficeID\n" +
                "                                    WHERE i.Status = \"В процессе\"";

        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        ResultSet res = statement.executeQuery();

        while (res.next()) {
            int reqID = res.getInt("reqid");
            String officee = res.getString("office");
            int npc = res.getInt("npc");
            String softName = res.getString("soft");
            String fio = res.getString("fio");

            requestsList.add(new RequestsE(reqID, fio, officee, npc, softName));
        }
        return requestsList;
    }

    //выдача idReq тому кто сделал заявку - начало
    public int getReqIDOnRequest(int npc, String office) throws SQLException, ClassNotFoundException {
        String sql = "SELECT r.RequestID as reqid FROM workstation w\n" +
                "                                                    JOIN installation i ON i.WorkstationID = w.WorkstationID\n" +
                "                                                    JOIN version v ON v.VersionID = i.VersionID\n" +
                "                                                    JOIN software s ON s.SoftwareID = v.SoftwareID\n" +
                "                                                    JOIN requestitem re ON re.VersionID = v.VersionID\n" +
                "                                                    JOIN request r ON r.RequestID = re.RequestID\n" +
                "                                                    JOIN users u ON u.UserID = r.UserID\n" +
                "                                                    JOIN office o ON w.OfficeID = o.OfficeID\n" +
                "                                                    WHERE i.Status = \"В процессе\" \n" +
                "                                                    AND w.ComputerNumber = ? \n" +
                "                                                    AND w.OfficeID = (SELECT o.OfficeID FROM office o WHERE o.Office = ?)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setInt(1, npc);
        statement.setString(2, office);

        int reqID = 0;
        ResultSet res = statement.executeQuery();

        while (res.next()) {
            reqID = res.getInt("reqid");
        }

        return reqID;
    }
    //выдача idReq тому кто сделал заявку - конец

    //обновление статуса на успешно - начало
    public void updateInstallationStatusOnConfirm(int idReq, int npc, String office) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE installation i \n" +
                "JOIN version v ON v.VersionID = i.VersionID \n" +
                "JOIN requestitem re ON v.VersionID = re.VersionID \n" +
                "JOIN request r ON r.RequestID = re.RequestID \n" +
                "JOIN workstation w ON w.WorkstationID = i.WorkstationID\n" +
                "SET i.Status = \"Успешно\" \n" +
                "WHERE r.RequestID = ? AND i.Status = \"В процессе\" AND w.ComputerNumber = ? AND w.OfficeID = (SELECT o.OfficeID FROM office o WHERE o.Office = ?)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setInt(1, idReq);
        statement.setInt(2, npc);
        statement.setString(3, office);

        statement.execute();
    }

    public void updateRequestStatusOnConfirm(int idReq) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE request r SET r.Status = \"Успешно\" WHERE r.RequestID = ?";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setInt(1, idReq);

        statement.execute();
    }
    //обновление статуса на успешно - конец
    //обновление статуса на отмена - начало

    public void updateStatusRequestOnCancel(int idReq) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE request r SET r.Status = \"Отменено\" WHERE r.RequestID = ?";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        statement.setInt(1, idReq);

        statement.execute();
    }

    public void updateInstallationOnCancel(int idReq, int pcn, String office) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE installation i \n" +
                "JOIN version v ON v.VersionID = i.VersionID \n" +
                "JOIN requestitem re ON v.VersionID = re.VersionID \n" +
                "JOIN request r ON r.RequestID = re.RequestID \n" +
                "JOIN workstation w ON w.WorkstationID = i.WorkstationID\n" +
                "SET i.Status = \"Отменено\" \n" +
                "WHERE r.RequestID = ? AND i.Status = \"В процессе\" AND w.ComputerNumber = ? AND w.OfficeID = (SELECT o.OfficeID FROM office o WHERE o.Office = ?)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setInt(1, idReq);
        statement.setInt(2, pcn);
        statement.setString(3, office);

        statement.execute();
    }
    //обновление статуса на отмена - конец
    //подтверждение заявки - конец
    // заявка - конец

    //метод для проверки повторяющихся логинов - начало
    public ArrayList<String> getLogins() throws SQLException, ClassNotFoundException {
        ArrayList<String> getLogins = new ArrayList<>();
        String sql = "SELECT Login from users";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);

        ResultSet res = statement.executeQuery();
        while (res.next()) {
            String login = res.getString("Login");
            getLogins.add(login);
        }
        return getLogins;
    }
    //метод для проверки повторяющихся логинов - конец

    //получение номера ПК для addWorkstation - начало
    public int getNumPCForAddWorkstation(String office) throws SQLException, ClassNotFoundException {
        String sql = "SELECT COUNT(w.ComputerNumber) as cnpc FROM workstation w WHERE w.OfficeID = (SELECT o.OfficeID FROM office o WHERE o.Office = ?)";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setString(1, office);

        int countPC = 0;
        ResultSet res = statement.executeQuery();
        while (res.next()) {
            countPC = res.getInt("cnpc");
        }
        return countPC;
    }
    //получение номера ПК для addWorkstation - конец

    //получение софт который не установлен на ПК - начало
    public ArrayList<String> getSoftWhereHaveNotPC(int npc, String office) throws SQLException, ClassNotFoundException {
        ArrayList<String> listSofts = new ArrayList<>();
        String sql = "SELECT s.Name AS soft FROM software s WHERE NOT EXISTS ( SELECT 1 FROM version v JOIN installation i ON v.VersionID = i.VersionID JOIN workstation w ON i.WorkstationID = w.WorkstationID WHERE i.Status IN ('Успешно', 'В процессе') AND w.ComputerNumber = ? AND w.OfficeID = ( SELECT o.OfficeID FROM office o WHERE o.Office = ?) AND s.SoftwareID = v.SoftwareID )";
        PreparedStatement statement = getDbConnection().prepareStatement(sql);
        statement.setInt(1, npc);
        statement.setString(2, office);

        ResultSet res = statement.executeQuery();
        while (res.next()) {
            String soft = res.getString("soft");

            listSofts.add(soft);
        }
        return listSofts;
    }
    //получение софт который не установлен на ПК - конец

}
