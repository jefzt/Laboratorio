package Gui;

import javax.swing.*;
import clases.Procesos;
import clases.ModeloDatos;
import entidades.Estudiante;

public class VentanaPromedio extends JFrame {
    private JTextField txtNombre, txtMateria, txtN1, txtN2, txtN3;
    private JLabel lblResultado;
    private ModeloDatos modelo;
    private Procesos procesos;

    public VentanaPromedio() {
        setTitle("Promedio Estudiantes");
        setSize(400, 450);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        modelo = new ModeloDatos();
        procesos = new Procesos();

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30,30,100,25);
        add(lblNombre);
        txtNombre = new JTextField();
        txtNombre.setBounds(120,30,200,25);
        add(txtNombre);

        JLabel lblMateria = new JLabel("Materia:");
        lblMateria.setBounds(30,70,100,25);
        add(lblMateria);
        txtMateria = new JTextField();
        txtMateria.setBounds(120,70,200,25);
        add(txtMateria);

        JLabel lblN1 = new JLabel("Nota 1:");
        lblN1.setBounds(30,120,100,25);
        add(lblN1);
        txtN1 = new JTextField();
        txtN1.setBounds(120,120,80,25);
        add(txtN1);

        JLabel lblN2 = new JLabel("Nota 2:");
        lblN2.setBounds(30,160,100,25);
        add(lblN2);
        txtN2 = new JTextField();
        txtN2.setBounds(120,160,80,25);
        add(txtN2);

        JLabel lblN3 = new JLabel("Nota 3:");
        lblN3.setBounds(30,200,100,25);
        add(lblN3);
        txtN3 = new JTextField();
        txtN3.setBounds(120,200,80,25);
        add(txtN3);

        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(30,260,300,25);
        add(lblResultado);

        JButton btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(60,320,120,30);
        add(btnCalcular);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(200,320,120,30);
        add(btnLimpiar);

        JButton btnLista = new JButton("Lista");
        btnLista.setBounds(130,360,120,30);
        add(btnLista);

        btnCalcular.addActionListener(e -> {
            Estudiante est = new Estudiante(
                txtNombre.getText(),
                txtMateria.getText(),
                Double.parseDouble(txtN1.getText()),
                Double.parseDouble(txtN2.getText()),
                Double.parseDouble(txtN3.getText()),
                0
            );

            double prom = procesos.calcularPromedio(est);
            String estado = procesos.estado(prom);
            est.setPromedio(prom);
            modelo.registrarEstudiante(est);

            lblResultado.setText("Resultado: " + prom + " - " + estado);
            lblResultado.setForeground(prom >= 3.0 ? java.awt.Color.blue : java.awt.Color.red);
        });

        btnLimpiar.addActionListener(e -> {
            txtNombre.setText("");
            txtMateria.setText("");
            txtN1.setText("");
            txtN2.setText("");
            txtN3.setText("");
            lblResultado.setText("Resultado:");
        });

        btnLista.addActionListener(e -> {
            new VentanaLista(modelo);
        });

        setVisible(true);
    }
}