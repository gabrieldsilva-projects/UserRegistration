package com.userregistration;

import com.userregistration.config.DatabaseConnection;
import com.userregistration.dao.UserDAO;
import com.userregistration.model.User;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        DatabaseConnection conexao = new DatabaseConnection();

        try (Connection conexaoBanco = conexao.getConnection()) {
            System.out.println("Conexão com o MySQL estabelecida!");
        } catch (SQLException erro) {
            System.out.println(erro.getMessage());
        }

        UserDAO userDAO = new UserDAO(conexao);

        // Cadastro de Usuários

        boolean cadastro = userDAO.cadastrar(
                "Gabriel Teste",
                "TI",
                "gabriel.teste@exemplo.com",
                "senhaTeste123");

        if (cadastro) {
            System.out.println("Usuário cadastrado com sucesso!");
        } else {
            System.out.println("Não foi possível cadastrar o usuário.");
        }

        User usuario = userDAO.buscarPorEmail("email@exemplo.com");

        // Atualizar Usuário

        if (usuario != null) {
            System.out.println(usuario.getName());
            boolean resultado = userDAO.atualizar(usuario.getIdUser(), "gabriel", "IT", "gabriel@gmail.com");

            if (resultado) {
                System.out.println("A atualização afetou um registro!");
            } else {
                System.out.println("Nenhum registro foi afetado ou ocorreu uma exceção!");
            }
        } else {
            System.out.println("Usuário Não encontrado!");
        }

        // Deletar Usuário

        if (usuario != null) {
            System.out.println(usuario.getIdUser());
            boolean resultadoDelete = userDAO.deletar(usuario.getIdUser());

            if (resultadoDelete) {
                System.out.println("Usuário excluido com sucesso!");
            } else {
                System.out.println("Não foi possível excluír o usuário!");
            }
        }

    }

}