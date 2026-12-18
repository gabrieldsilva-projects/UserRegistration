package com.userregistration.controller;

import com.userregistration.dao.UserDAO;
import com.userregistration.model.User;

public class UserController {

    private UserDAO userDAO;

    public UserController(UserDAO userDAO) {
        this.userDAO = userDAO;

    }

    // Recebe os dados | Envia para o UserDAO | Devolve o resultado
    public boolean cadastrar(String name, String departament, String email, String password) {

        boolean resultado = userDAO.cadastrar(name, departament, email, password);
        return resultado;
    }

    public User buscarPorEmail(String email) {
        User resultado = userDAO.buscarPorEmail(email);
        return resultado;
    }

    public boolean atualizar(int idUser, String name, String departament, String email) {
        boolean resultado = userDAO.atualizar(idUser, name, departament, email);
        return resultado;
    }

    public boolean deletar(int idUser) {
        boolean resultado = userDAO.deletar(idUser);
        return resultado;
    }

}
