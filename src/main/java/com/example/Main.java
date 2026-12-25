package com.example;

import com.example.database.Connect;

import com.example.views.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        Connect conn = new Connect();
       conn.obterconexao();

        views telaprincipal = new views();
        telaprincipal.setVisible(true);

    }
}