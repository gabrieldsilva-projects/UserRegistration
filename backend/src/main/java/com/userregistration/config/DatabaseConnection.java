package com.userregistration.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private String host;
    private int port;
    private String database;
    private String user;
    private String password;

    public DatabaseConnection() {
        this.host = "localhost";
        this.port = 3306;
        this.database = "user_registration";
        this.user = "root";
        this.password = "";

    }

    public DatabaseConnection(String host, int port, String database, String user, String password) {
        this.host = host;
        this.port = port;
        this.database = database;
        this.user = user;
        this.password = password;
    }


    public Connection getConnection() throws SQLException{ // Estabelece a conexão com o MySQL e retorna o objeto Connection
        String url = "jdbc:mysql://" + host + ":" + port + "/" + database;

        return DriverManager.getConnection(url, user, password);

    }
}

