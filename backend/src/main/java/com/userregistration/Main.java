package com.userregistration;

import com.userregistration.config.DatabaseConnection;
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

    }
}
