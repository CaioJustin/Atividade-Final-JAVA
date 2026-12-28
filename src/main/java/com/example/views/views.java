package com.example.views;

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class views extends JFrame {

    JPanel painelPriPanel = new JPanel();

    public views() {
        super("JAVA IOT | Tela Principal |");
        painelPriPanel.setLayout(new BorderLayout());
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        add(painelPriPanel);

    }

    // Mexendo com botao
    JButton BFuncionario = new JButton("Funcionario");
    JButton BCaminho = new JButton("Caminhão");
    JButton Bendereco = new JButton("Endereço");
    JButton BManutencao = new JButton("Manutenção");
    JButton BProduto = new JButton("Produto");
    JButton BFluxo = new JButton("Fluxo");
    JButton BCliente = new JButton("Cliente");
    JButton BFornecodor = new JButton("Fornecedor");
    JButton BContato = new JButton("Contato");

    ArrayList<JButton> arraybotao = new ArrayList<>();

    JPanel JPanelButton = new JPanel();

    public void add_botao_arraylist() {

        arraybotao.add(BFuncionario);
        arraybotao.add(BCaminho);
        arraybotao.add(Bendereco);
        arraybotao.add(BManutencao);
        arraybotao.add(BProduto);
        arraybotao.add(BFluxo);
        arraybotao.add(BCliente);
        arraybotao.add(BFornecodor);
        arraybotao.add(BContato);

        for (JButton botao : arraybotao) {
            botao.setBackground(Color.YELLOW);
            botao.setForeground(Color.WHITE);
            botao.setFont(new Font("Serif", Font.BOLD, 48));
            JPanelButton.add(botao);
        };

    }

    //Esse PlaceButton vai possuir layout GridLayout para torna todos os button do mesmo tamanho 
     JPanel placeButton = new JPanel();
    public void CriandoJPanelDosBotoes_e_AdicionandoOs(){

    }



}
