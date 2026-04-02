package vista;

import javax.swing.*;

public class VentanaPrincipal extends JFrame {

    public JTextField txtNombre, txtApellido, txtEdad, txtTelefono, txtTipo;
    public JTextField txtProducto, txtPrecio, txtCantidad;

    public JButton btnCompra, btnMostrar, btnLimpiar, btnVerCompras;

    public JLabel lblResultado;

    public VentanaPrincipal() {
        setTitle("DON APARATO");
        setSize(400, 550);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("Nombre:")).setBounds(20, 20, 100, 25);
        txtNombre = new JTextField();
        txtNombre.setBounds(120, 20, 200, 25);
        add(txtNombre);
        
        add(new JLabel("Apellido:")).setBounds(20, 60, 100, 25);
        txtApellido = new JTextField();
        txtApellido.setBounds(120, 60, 200, 25);
        add(txtApellido);

        add(new JLabel("Edad:")).setBounds(20, 100, 100, 25);
        txtEdad = new JTextField();
        txtEdad.setBounds(120, 100, 200, 25);
        add(txtEdad);

        add(new JLabel("Teléfono:")).setBounds(20, 140, 100, 25);
        txtTelefono = new JTextField();
        txtTelefono.setBounds(120, 140, 200, 25);
        add(txtTelefono);

        add(new JLabel("Tipo:")).setBounds(20, 180, 100, 25);
        txtTipo = new JTextField();
        txtTipo.setBounds(120, 180, 200, 25);
        add(txtTipo);

        add(new JLabel("Producto:")).setBounds(20, 220, 100, 25);
        txtProducto = new JTextField();
        txtProducto.setBounds(120, 220, 200, 25);
        add(txtProducto);

        add(new JLabel("Precio:")).setBounds(20, 260, 100, 25);
        txtPrecio = new JTextField();
        txtPrecio.setBounds(120, 260, 200, 25);
        add(txtPrecio);

        add(new JLabel("Cantidad:")).setBounds(20, 300, 100, 25);
        txtCantidad = new JTextField();
        txtCantidad.setBounds(120, 300, 200, 25);
        add(txtCantidad);

        btnCompra = new JButton("Realizar Compra");
        btnCompra.setBounds(20, 350, 150, 30);
        add(btnCompra);

        btnMostrar = new JButton("Mostrar Datos");
        btnMostrar.setBounds(180, 350, 150, 30);
        add(btnMostrar);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(20, 390, 150, 30);
        add(btnLimpiar);
        
        btnVerCompras = new JButton("Ver Compras");
        btnVerCompras.setBounds(180, 390, 150, 30);
        add(btnVerCompras);

        lblResultado = new JLabel("");
        lblResultado.setBounds(50, 440, 400, 200);
        add(lblResultado);
    }
}
