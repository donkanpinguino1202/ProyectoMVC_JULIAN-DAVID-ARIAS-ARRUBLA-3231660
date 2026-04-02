package vista;

import javax.swing.*;

public class VentanaLogin extends JFrame {

    public JTextField txtUsuario;
    public JPasswordField txtClave;
    public JButton btnLogin;

    public VentanaLogin() {
        setTitle("LOGIN");
        setSize(300, 200);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("Usuario:")).setBounds(20, 30, 80, 25);
        txtUsuario = new JTextField();
        txtUsuario.setBounds(100, 30, 150, 25);
        add(txtUsuario);

        add(new JLabel("Clave:")).setBounds(20, 70, 80, 25);
        txtClave = new JPasswordField();
        txtClave.setBounds(100, 70, 150, 25);
        add(txtClave);

        btnLogin = new JButton("Ingresar");
        btnLogin.setBounds(80, 110, 120, 30);
        add(btnLogin);
    }
}
