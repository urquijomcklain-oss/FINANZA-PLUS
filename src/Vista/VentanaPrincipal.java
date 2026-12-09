/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import Controlador.ControladorCliente;
import modelo.Cliente;
import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private ControladorCliente controlador = new ControladorCliente();

    private Color azul = new Color(10, 43, 78);
    private Color dorado = new Color(220, 177, 65);
    private Color blanco = Color.WHITE;

    private JTextField txtNombre;
    private JTextField txtFecha;
    private JTextField txtProfesion;
    private JTextField txtSalario1;
    private JTextField txtSalario2;
    private JTextField txtSalario3;
    private JLabel lblResultado;

    public VentanaPrincipal() {

        setTitle("FINANZA+ - Panel Principal");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel principal = new JPanel(new BorderLayout());
        principal.setBackground(blanco);

        // ENCABEZADO
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(azul);
        encabezado.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        JLabel titulo = new JLabel("FINANZA+");
        titulo.setForeground(blanco);
        titulo.setFont(new Font("Arial", Font.BOLD, 30));

        JLabel eslogan = new JLabel("Tu futuro, nuestras soluciones.");
        eslogan.setForeground(dorado);
        eslogan.setFont(new Font("Arial", Font.ITALIC, 17));

        encabezado.add(titulo, BorderLayout.WEST);
        encabezado.add(eslogan, BorderLayout.EAST);

        // PESTAÑAS
        JTabbedPane pestañas = new JTabbedPane();
        pestañas.setFont(new Font("Arial", Font.BOLD, 14));

        pestañas.addTab("Quienes Somos", crearPanelInicio());
        pestañas.addTab("Registro de Clientes", crearPanelRegistro());

        JPanel panelCerrar = new JPanel();
        panelCerrar.setBackground(blanco);

        JButton btnCerrar = new JButton("Cerrar Sesion");
        btnCerrar.setFont(new Font("Arial", Font.BOLD, 16));
        btnCerrar.setBackground(azul);
        btnCerrar.setForeground(blanco);

        btnCerrar.addActionListener(e -> {
            new Login().setVisible(true);
            dispose();
        });

        panelCerrar.add(btnCerrar);
        pestañas.addTab("Cerrar Sesion", panelCerrar);

        principal.add(encabezado, BorderLayout.NORTH);
        principal.add(pestañas, BorderLayout.CENTER);

        add(principal);
    }

    // PANEL QUIENES SOMOS
    private JPanel crearPanelInicio() {

        JPanel panel = new JPanel(new GridLayout(3, 1, 15, 15));
        panel.setBackground(blanco);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel titulo = new JLabel("Bienvenido a FINANZA+");
        titulo.setFont(new Font("Arial", Font.BOLD, 25));
        titulo.setForeground(azul);

        JTextArea mision = new JTextArea(
            "MISION\n\nBrindar soluciones financieras rapidas, seguras y confiables para nuestros clientes."
        );

        JTextArea vision = new JTextArea(
            "VISION\n\nSer una empresa lider en prestamos digitales en Colombia."
        );

        configurarTexto(mision);
        configurarTexto(vision);

        JButton btnVideo = new JButton("Ver Video Corporativo");
        btnVideo.setBackground(dorado);
        btnVideo.setFont(new Font("Arial", Font.BOLD, 15));

        btnVideo.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Aqui puedes agregar el enlace del video corporativo.");
        });

        panel.add(titulo);
        panel.add(mision);
        panel.add(vision);
        panel.add(btnVideo);

        return panel;
    }

    // PANEL DE REGISTRO
    private JPanel crearPanelRegistro() {

        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(blanco);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel titulo = new JLabel("FORMULARIO DE REGISTRO");
        titulo.setFont(new Font("Arial", Font.BOLD, 23));
        titulo.setForeground(azul);

        JPanel formulario = new JPanel(new GridLayout(6, 2, 12, 12));
        formulario.setBackground(blanco);

        txtNombre = new JTextField();
        txtFecha = new JTextField();
        txtProfesion = new JTextField();
        txtSalario1 = new JTextField();
        txtSalario2 = new JTextField();
        txtSalario3 = new JTextField();

        agregarCampo(formulario, "Primer nombre:", txtNombre);
        agregarCampo(formulario, "Fecha de nacimiento:", txtFecha);
        agregarCampo(formulario, "Profesion:", txtProfesion);
        agregarCampo(formulario, "Ultimo salario 1:", txtSalario1);
        agregarCampo(formulario, "Ultimo salario 2:", txtSalario2);
        agregarCampo(formulario, "Ultimo salario 3:", txtSalario3);

        lblResultado = new JLabel("Resultado del analisis");
        lblResultado.setFont(new Font("Arial", Font.BOLD, 18));
        lblResultado.setForeground(azul);
        lblResultado.setHorizontalAlignment(JLabel.CENTER);

        JButton btnGuardar = new JButton("Guardar Cliente");
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 16));
        btnGuardar.setBackground(azul);
        btnGuardar.setForeground(blanco);

        btnGuardar.addActionListener(e -> guardarCliente());

        JPanel inferior = new JPanel(new GridLayout(2, 1, 10, 10));
        inferior.setBackground(blanco);
        inferior.add(lblResultado);
        inferior.add(btnGuardar);

        panel.add(titulo, BorderLayout.NORTH);
        panel.add(formulario, BorderLayout.CENTER);
        panel.add(inferior, BorderLayout.SOUTH);

        return panel;
    }

    private void agregarCampo(JPanel panel, String texto, JTextField campo) {

        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 14));
        etiqueta.setForeground(azul);

        campo.setFont(new Font("Arial", Font.PLAIN, 15));

        panel.add(etiqueta);
        panel.add(campo);
    }

    private void configurarTexto(JTextArea texto) {

        texto.setFont(new Font("Arial", Font.PLAIN, 17));
        texto.setForeground(azul);
        texto.setBackground(new Color(240, 244, 249));
        texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        texto.setEditable(false);
        texto.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    private void guardarCliente() {

        try {

            String nombre = txtNombre.getText();
            String fecha = txtFecha.getText();
            String profesion = txtProfesion.getText();

            if (nombre.isEmpty() || fecha.isEmpty()
                || profesion.isEmpty() || txtSalario1.getText().isEmpty()
                || txtSalario2.getText().isEmpty()
                || txtSalario3.getText().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Complete todos los campos.");
                return;
            }

            double salario1 = Double.parseDouble(txtSalario1.getText());
            double salario2 = Double.parseDouble(txtSalario2.getText());
            double salario3 = Double.parseDouble(txtSalario3.getText());

            double promedio = (salario1 + salario2 + salario3) / 3;

            Cliente cliente = new Cliente(
                nombre, fecha, profesion, promedio
            );

            controlador.guardarCliente(cliente);

            if (promedio > 3000000) {

                lblResultado.setText("PRESTAMO APROBADO - $" + promedio);
                lblResultado.setForeground(new Color(0, 140, 60));

            } else {

                lblResultado.setText("PRESTAMO RECHAZADO - $" + promedio);
                lblResultado.setForeground(Color.RED);
            }

            JOptionPane.showMessageDialog(this,
                "Cliente guardado correctamente.");

            txtNombre.setText("");
            txtFecha.setText("");
            txtProfesion.setText("");
            txtSalario1.setText("");
            txtSalario2.setText("");
            txtSalario3.setText("");

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                "Ingrese salarios validos usando solo numeros.");
        }
    }
}