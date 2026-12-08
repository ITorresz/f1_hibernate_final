package com.example.view;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import com.example.controller.PaisController;

public class PaisView extends JFrame{
    private PaisController paisController;
    private JTextField txtNome = new JTextField(20);
    private JTextField txtContinente = new JTextField(20);
    private JButton btnSalvar = new JButton("Salvar");
    
    public PaisView(PaisController paisController){
        this.paisController=paisController;
        setTitle("Cadastro de pais");
        setSize(350,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4,2,10,20));

        add(new JLabel("Nome do pais"));
        add(txtNome);
        add(new JLabel("Nome do continente"));
        add(txtContinente);
        add(btnSalvar);

        btnSalvar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                String nome = txtNome.getText();
                String continente = txtContinente.getText();
                paisController.salvar(nome, continente);

                txtNome.setText("");
                txtContinente.setText("");
            }
        });
    }

}
