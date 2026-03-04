package Gui;

import javax.swing.*;
import clases.ModeloDatos;

public class VentanaLista extends JFrame {
    private JTextArea areaTexto;

    public VentanaLista(ModeloDatos modelo) {
        setTitle("Lista de Estudiantes");
        setSize(400,400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        areaTexto = new JTextArea();
        areaTexto.setBounds(20,20,350,300);
        add(areaTexto);

        areaTexto.setText(modelo.imprimirLista());

        setVisible(true);
    }
}