package com.example.view;

import java.awt.*;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import com.example.Pais;
import com.example.controller.EquipeController;

public class EquipeView extends JFrame{
    private EquipeController equipeController;
    private JTextField txtNome = new JTextField(20);
    private JTextField txtFornecedormotor = new JTextField(20);
    private JComboBox<Pais> cbPais = new JComboBox<>();
    private JButton btnSalvar = new JButton("Salvar");

    public EquipeView(EquipeController equipeController){
        this.equipeController = equipeController;
        setTitle("Cadastro de equipe");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5,2,10,20));
        List<Pais> paises = equipeController.buscarPaises();
        for(Pais p : paises){
            cbPais.addItem(p);
        }
        add(new JLabel("Nome da equipe"));
        add(txtNome);
        add(new JLabel("Fornecedor do motor"));
        add(txtFornecedormotor);
        add(new JLabel("Pais"));
        add(cbPais);
        add(btnSalvar);

        btnSalvar.addActionListener(e -> {
            String nome = txtNome.getText();
            String fornecedorMotor = txtFornecedormotor.getText();
            Pais paisseleionado = (Pais) cbPais.getSelectedItem();
            
            if(paisseleionado != null){
                equipeController.salvar(nome, fornecedorMotor, paisseleionado);
                JOptionPane.showMessageDialog(this, "Equipe salva com sucesso!");
                txtFornecedormotor.setText("");
                cbPais.setSelectedIndex(0);
            }else{
                JOptionPane.showMessageDialog(this, "Selecione um pais para a equipe.");
            }
        });
    }

}
