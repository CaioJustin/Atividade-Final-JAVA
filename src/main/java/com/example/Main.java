package com.example;

import com.example.database.Connect;


public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        Connect conn = new Connect();
       conn.obterconexao();
    }
}