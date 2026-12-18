package com.userregistration.dao;

import com.userregistration.config.DatabaseConnection;
import com.userregistration.model.User;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;

public class UserDAO {

    private DatabaseConnection conexao;

    public UserDAO(DatabaseConnection conexao) {
        this.conexao = conexao;

    }

    public boolean cadastrar(String name, String departament, String email, String password) { // metodo com os campos
                                                                                               // do banco

        String sql = "INSERT INTO user (name, departament, email, password) VALUES (?, ?, ?, ?)"; // Script SQL para
                                                                                               // inserir dados no banco

        try (Connection conexaoBanco = conexao.getConnection();
                PreparedStatement comando = conexaoBanco.prepareStatement(sql);) {
            // Operações com o banco

            comando.setString(1, name);
            comando.setString(2, departament);
            comando.setString(3, email);
            comando.setString(4, password);

            int executarComando = comando.executeUpdate(); // executeUpdate() executa comandos DML
            return executarComando > 0;

        } catch (SQLException erro) {
            System.out.println(erro.getMessage());
            return false;
        }

    }

    public User buscarPorEmail(String email) {
        String sql = "SELECT idUser, name, departament, email FROM User WHERE email = ?";

        try (Connection conexaoBanco = conexao.getConnection();
                PreparedStatement comando = conexaoBanco.prepareStatement(sql);) {
            comando.setString(1, email);

            try (ResultSet resultado = comando.executeQuery();) {
                // Resultado da operação

                if (resultado.next()) {

                    int idUser = resultado.getInt("idUser");
                    String name = resultado.getString("name");
                    String departament = resultado.getString("departament");
                    String emailUsuario = resultado.getString("email");

                    User usuario = new User(idUser, name, departament, emailUsuario);
                    // Usuário encontrado
                    return usuario;

                } else {
                    return null;
                }

            }

        } catch (SQLException erro) {
            // tratamento do erro
            System.out.println(erro.getMessage());
            return null;
        }
    }

    public boolean atualizar(int idUser, String name, String departament, String email) {
        String sql = "UPDATE user SET name = ?, departament = ?,  email = ? WHERE idUser = ?";

        try (Connection conexaoBanco = conexao.getConnection();
                PreparedStatement comando = conexaoBanco.prepareStatement(sql);) {

            comando.setString(1, name);
            comando.setString(2, departament);
            comando.setString(3, email);
            comando.setInt(4, idUser);
            int executarComando = comando.executeUpdate();
            return executarComando > 0;

        } catch (SQLException erro) {
            System.out.println(erro.getMessage());
            return false;
        }
    }

    public boolean deletar(int idUser) {
        String sql = "DELETE FROM user WHERE idUser = ?";

        try (Connection conexaoBanco = conexao.getConnection();
                PreparedStatement comando = conexaoBanco.prepareStatement(sql);) {
            comando.setInt(1, idUser);
            int executarDelete = comando.executeUpdate();
            return executarDelete > 0;
        } catch (SQLException erro) {
            System.out.println(erro.getMessage());
            return false;
        }
    }
}