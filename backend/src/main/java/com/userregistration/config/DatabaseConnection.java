package com.userregistration.config;

public class DatabaseConnection {
    private String host;
    private int port;
    private String database;
    private String user;
    private String password;

    public DatabaseConnection() {
    this.host="localhost";
    this.port=3306;
    this.database="user_registration";
    this.user="root";
    this.password="";

    }
}
