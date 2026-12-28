package com.example;

import com.example.database.Connect;

import com.example.views.*;

import javax.swing.UIManager;
import javax.swing.UIManager.*;
import javax.swing.UIManager.LookAndFeelInfo;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

            try {
                for (LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                    if("Nimbus".equals(info.getName())){
                        UIManager.setLookAndFeel(info.getClassName());
                        break;
                    }
                }

            } catch (Exception e) {
                System.out.println(0);
                System.err.println("Error de :"+e.getMessage());
            }

        Connect conn = new Connect();
       conn.obterconexao();

        views telaprincipal = new views();
        telaprincipal.setVisible(true);

    }
}