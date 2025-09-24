package com.gestaoprojetos;

import java.sql.Connection;
import java.sql.DriverManager;


public class Conexao {
    private static final String URL = "jdbc:postgresql://localhost:5432/gestaoprojetos";
    private static final String USER = "postgres"; 
    private static final String PASSWORD = "levieliane"; 

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            throw new RuntimeException("Erro na conexão: " + e.getMessage());
        }
    }
}

