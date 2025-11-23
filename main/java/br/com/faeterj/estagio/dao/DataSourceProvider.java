package br.com.faeterj.estagio.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataSourceProvider {

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        // 1. Tenta pegar a variável do RENDER
        String cloudUrl = System.getenv("MYSQL_URL");
        
        if (cloudUrl != null) {
            // Modo Nuvem (Render/Aiven)
            return DriverManager.getConnection(cloudUrl);
        } else {
            // Modo Local (XAMPP)
            String localUrl = "jdbc:mysql://localhost:3306/sistema_estagio?useTimezone=true&serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true&useUnicode=true&characterEncoding=UTF-8";
            return DriverManager.getConnection(localUrl, "root", "");
        }
    }
    
    public static DataSourceProvider getDataSource() {
        return new DataSourceProvider();
    }
}