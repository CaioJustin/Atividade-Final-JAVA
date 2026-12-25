package com.example.database;

import io.github.cdimascio.dotenv.*;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class Connect {
    
    Dotenv dotenv = Dotenv.load();

   private  String senha= dotenv.get("kEY");
   private  String url=  dotenv.get("URL");
   private  String user = dotenv.get("USER");
    
    public  Connection obterconexao(){
        try {
            System.out.println("\nBanco de dados Conectado com Sucesso!!");
            return DriverManager.getConnection(url, user, senha);
        } catch (SQLException e) {
            System.out.println("\nError ao Conectar o Banco de dados :"+e.getMessage());
            return null;
        }
        
    }
     
}
