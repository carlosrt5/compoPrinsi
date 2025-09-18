/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electrisidad.ct.componentesprincipales;


import javax.swing.*;


import java.awt.*;
import java.awt.event.*;

public class ComponentesPrincipales extends JFrame {

    public ComponentesPrincipales() {
        setTitle("Formulario en Swing");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(6, 1, 10, 10));
        panelPrincipal.setBackground(new Color(240, 240, 240));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel nombreLabel = new JLabel("Nombre:");
        nombreLabel.setForeground(Color.cyan);
        JTextField nombreTextField = new JTextField();

        JLabel edadLabel = new JLabel("Edad:");
        edadLabel.setForeground(Color.MAGENTA);
        JTextField edadTextField = new JTextField();

        JButton enviarButton = new JButton("Enviar");
        enviarButton.setBackground(new Color(70, 130, 180));
        enviarButton.setForeground(Color.GREEN);
        
        JTextArea resultadoArea = new JTextArea();
        resultadoArea.setEditable(false);
        resultadoArea.setBackground(new Color(250, 250, 250));
        JScrollPane scrollPane = new JScrollPane(resultadoArea);

        enviarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = nombreTextField.getText();
                String edad = edadTextField.getText();
                String resultado = "Nombre: " + nombre + ", Edad: " + edad + "\n";
                resultadoArea.append(resultado);
                nombreTextField.setText("");
                edadTextField.setText("");
            }
        });

        panelPrincipal.add(nombreLabel);
        panelPrincipal.add(nombreTextField);
        panelPrincipal.add(edadLabel);
        panelPrincipal.add(edadTextField);
        panelPrincipal.add(enviarButton);
        panelPrincipal.add(scrollPane);

        add(panelPrincipal);
        
        setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ComponentesPrincipales();
        });
    }
}