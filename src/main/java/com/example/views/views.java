package com.example.views;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

public class views extends JFrame {

    ViewImagePanel ViewImagePane = new ViewImagePanel(new BorderLayout());

    public void CriandoPanelComImagem() {
        InputStream arquivo = getClass().getResourceAsStream("/Images/TelaPrincipalimg.png");
       
        if (arquivo == null) {
        System.out.println("Imagem não encontrada!");
        return;
    }

        try {
            BufferedImage imagem = ImageIO.read(arquivo);

            if(imagem ==null){
                System.out.println("essa imagem esta vazia ");
            }
            
            ViewImagePane.setImage(imagem);
        } catch (IOException e) {
            System.out.println("Error de :" + e.getMessage());
        }
        ;


    }

    public views() {
        super("JAVA IOT | Tela Principal |");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        CriandoPanelComImagem();

        ViewImagePane.add(JPanelButton, BorderLayout.WEST);
        add_botao_arraylist();

        add(ViewImagePane);

        setVisible(true);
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
        GridLayout layoutbutton = new GridLayout(0, 1);
        JPanelButton.setLayout(layoutbutton);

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
            botao.setBackground(Color.ORANGE);
            botao.setForeground(Color.WHITE);
            botao.setPreferredSize(new Dimension(150, 20));
            botao.setFont(new Font("Serif", Font.BOLD, 20));
            JPanelButton.add(botao);
        }
        ;

    }

}
