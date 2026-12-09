/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private Color azul = new Color(10, 43, 78);
    private Color dorado = new Color(220, 177, 65);
    private Color blanco = Color.WHITE;

    private JTextField txtUsuario;
    private JPasswordField txtContrasena;

    public Login() {

        setTitle("FINANZA+ - Inicio de Sesion");
        setSize(550, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel principal = new JPanel(new BorderLayout());
        principal.setBackground(blanco);

        // PANEL IZQUIERDO
        JPanel panelLogo = new JPanel(new GridLayout(3, 1));
        panelLogo.setBackground(azul);
        panelLogo.setBorder(
            BorderFactory.createEmptyBorder(40, 15, 40, 15)
        );

        JLabel icono = new JLabel("FINANZA+");
        icono.setFont(new Font("Arial", Font.BOLD, 32));
        icono.setForeground(dorado);
        icono.setHorizontalAlignment(JLabel.CENTER);

        JLabel lema = new JLabel("Tu futuro, nuestras soluciones.");
        lema.setFont(new Font("Arial", Font.ITALIC, 15));
        lema.setForeground(blanco);
        lema.setHorizontalAlignment(JLabel.CENTER);

        JLabel empresa = new JLabel("SERVICIOS FINANCIEROS");
        empresa.setFont(new Font("Arial", Font.BOLD, 12));
        empresa.setForeground(blanco);
        empresa.setHorizontalAlignment(JLabel.CENTER);

        panelLogo.add(icono);
        panelLogo.add(lema);
        panelLogo.add(empresa);

        // PANEL DERECHO
        JPanel panelLogin = new JPanel(new GridLayout(7, 1, 8, 8));
        panelLogin.setBackground(blanco);
        panelLogin.setBorder(
            BorderFactory.createEmptyBorder(35, 25, 35, 25)
        );

        JLabel titulo = new JLabel("Iniciar Sesion");
        titulo.setFont(new Font("Arial", Font.BOLD, 25));
        titulo.setForeground(azul);
        titulo.setHorizontalAlignment(JLabel.CENTER);

        JLabel subtitulo = new JLabel("Accede a tu cuenta");
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitulo.setForeground(azul);
        subtitulo.setHorizontalAlignment(JLabel.CENTER);

        JLabel usuario = new JLabel("Usuario:");
        usuario.setForeground(azul);
        usuario.setFont(new Font("Arial", Font.BOLD, 14));

        txtUsuario = new JTextField();
        txtUsuario.setFont(new Font("Arial", Font.PLAIN, 15));

        JLabel contrasena = new JLabel("Contrasena:");
        contrasena.setForeground(azul);
        contrasena.setFont(new Font("Arial", Font.BOLD, 14));

        txtContrasena = new JPasswordField();
        txtContrasena.setFont(new Font("Arial", Font.PLAIN, 15));

        JButton btnIngresar = new JButton("INGRESAR");
        btnIngresar.setBackground(azul);
        btnIngresar.setForeground(blanco);
        btnIngresar.setFont(new Font("Arial", Font.BOLD, 16));

        btnIngresar.addActionListener(e -> ingresar());

        panelLogin.add(titulo);
        panelLogin.add(subtitulo);
        panelLogin.add(usuario);
        panelLogin.add(txtUsuario);
        panelLogin.add(contrasena);
        panelLogin.add(txtContrasena);
        panelLogin.add(btnIngresar);

        principal.add(panelLogo, BorderLayout.WEST);
        principal.add(panelLogin, BorderLayout.CENTER);

        add(principal);
    }

    private void ingresar() {

        String usuario = txtUsuario.getText();
        String contrasena = new String(txtContrasena.getPassword());

        if (usuario.equals("Admin1") &&
            contrasena.equals("Empresa1")) {

            JOptionPane.showMessageDialog(this,
                "Bienvenido a FINANZA+");

            new VentanaPrincipal().setVisible(true);
            dispose();

        } else {

            JOptionPane.showMessageDialog(this,
                "Usuario o contrasena incorrectos.");

            txtContrasena.setText("");
        }
    }
}