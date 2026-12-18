package com.userregistration.model;

public class User {
    private int idUser;
    private String name;
    private String departament;
    private String email;

    public User(int IdUser, String name, String departament, String email) {

        this.idUser = IdUser;
        this.name = name;
        this.departament = departament;
        this.email = email;
    }

    public int getIdUser() {
        return idUser;
    }

    public String getName() {
        return name;
    }
    
    public String getDepartament() {
        return departament;
    }

    public String getEmail() {
        return email;
    }
    

}
