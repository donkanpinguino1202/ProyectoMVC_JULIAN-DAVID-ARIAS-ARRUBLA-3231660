package controlador;

import modelo.dao.UsuarioDAO;
import modelo.dao.CompraDAO;
import modelo.dao.LoginDAO;

import modelo.dto.UsuarioDTO;
import modelo.dto.CompraDTO;
import modelo.dto.LoginDTO;

import vista.VentanaPrincipal;
import vista.VentanaLogin;
import vista.VentanaCompras;

import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Controlador {

    private VentanaPrincipal vista;
    private VentanaLogin loginVista;
    private VentanaCompras ventanaCompras;

    private UsuarioDAO usuarioDAO;
    private CompraDAO compraDAO;
    private LoginDAO loginDAO;

    public Controlador(VentanaLogin loginVista, VentanaPrincipal vista) {
        this.loginVista = loginVista;
        this.vista = vista;
        this.ventanaCompras = new VentanaCompras();
        this.usuarioDAO = new UsuarioDAO();
        this.compraDAO = new CompraDAO();
        this.loginDAO = new LoginDAO();
    }

    public void iniciar() {
        loginVista.btnLogin.addActionListener(e -> validarLogin());
        vista.btnCompra.addActionListener(e -> realizarCompra());
        vista.btnMostrar.addActionListener(e -> mostrarDatos());
        vista.btnLimpiar.addActionListener(e -> limpiar());
        vista.btnVerCompras.addActionListener(e -> mostrarCompras());
        ventanaCompras.btnCerrar.addActionListener (e -> ventanaCompras.dispose());
    }

    public void validarLogin() {
        String usuario = loginVista.txtUsuario.getText();
        String clave = new String(loginVista.txtClave.getPassword());
        LoginDTO login = loginDAO.validar(usuario, clave);

        if (login != null) {
            String rol = login.getRol();
            JOptionPane.showMessageDialog(loginVista, "Bienvenido " + rol);

            loginVista.dispose();
            vista.setVisible(true);

            vista.setTitle("Sistema DON APARATO - " + rol);

            if (rol.equals("USUARIO")) {
                vista.btnLimpiar.setEnabled(false);
            } else if (rol.equals("ADMINISTRADOR")) {
                vista.btnLimpiar.setEnabled(true);
            }
        } else {
            JOptionPane.showMessageDialog(loginVista, "Usuario o clave incorrectos");
        }
    }

    public void realizarCompra() {
    try {
        String nombre = vista.txtNombre.getText().trim();
        String apellido = vista.txtApellido.getText().trim();
        String edadStr = vista.txtEdad.getText().trim();
        String telefono = vista.txtTelefono.getText().trim();
        String tipo = vista.txtTipo.getText().trim().toUpperCase();
        
        if (nombre.isEmpty() || apellido.isEmpty() || edadStr.isEmpty() || 
            telefono.isEmpty() || tipo.isEmpty() ||
            vista.txtProducto.getText().trim().isEmpty() ||
            vista.txtPrecio.getText().trim().isEmpty() ||
            vista.txtCantidad.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Todos los campos son obligatorios");
            return;
        }

        if (!tipo.matches("[ABC]")) {
            JOptionPane.showMessageDialog(vista, "Tipo inválido. Debe ser A, B o C");
            return;
        }

        int edad = Integer.parseInt(edadStr);
        double precio = Double.parseDouble(vista.txtPrecio.getText().trim());
        int cantidad = Integer.parseInt(vista.txtCantidad.getText().trim());
        
        UsuarioDTO usuario = new UsuarioDTO(nombre, apellido, edad, telefono, tipo);
        usuarioDAO.guardar(usuario);

        double total = precio * cantidad;
        double descuento = 0;

        switch (tipo) {
            case "A": descuento = total * 0.40; break;
            case "B": descuento = total * 0.20; break;
            case "C": descuento = total * 0.10; break;
        }

        double totalFinal = total - descuento;
        CompraDTO compra = new CompraDTO(vista.txtProducto.getText(), precio, cantidad, descuento, totalFinal);
        compraDAO.guardar(compra);

        JOptionPane.showMessageDialog(vista, "Compra registrada correctamente\nTotal con descuento: $" + totalFinal);

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(vista, "Edad, precio y cantidad deben ser números válidos");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(vista, "Error al registrar la compra");
    }
}
    
    public void mostrarDatos() {
        ArrayList<UsuarioDTO> listaUsuarios = usuarioDAO.obtener();
        ArrayList<CompraDTO> listaCompras = compraDAO.obtener();
        
        if (!listaUsuarios.isEmpty() && !listaCompras.isEmpty()) {
        UsuarioDTO usuario = listaUsuarios.get(listaUsuarios.size() - 1);
        CompraDTO compra = listaCompras.get(listaCompras.size() - 1);

        String datos =
                "Nombre y Apellido: " + usuario.getNombre() + " " + usuario.getApellido()
                + "\nEdad: " + usuario.getEdad()
                + "\nTeléfono: " + usuario.getTelefono()
                + "\nTipo: " + usuario.getTipo()
                + "\nProducto: " + compra.getProducto()
                + "\nPrecio: $" + compra.getPrecio()
                + "\nCantidad: " + compra.getCantidad();
        
        vista.lblResultado.setText("<html>" + datos.replace("\n", "<br>") + "</html>");
        } else {
        JOptionPane.showMessageDialog(vista, "No hay datos registrados");
    }
}
    
    public void mostrarCompras() {
        ventanaCompras.modeloTabla.setRowCount(0);
        ArrayList<UsuarioDTO> usuarios = usuarioDAO.obtener();
        ArrayList<CompraDTO> compras = compraDAO.obtener();
        for (int i = 0; i < compras.size(); i++) {
            
            UsuarioDTO usuario = usuarios.get(i);
            CompraDTO compra = compras.get(i);
            
            Object fila[] = {
            usuario.getNombre(),
            usuario.getApellido(),
            usuario.getEdad(),
            usuario.getTelefono(),
            usuario.getTipo(),
            compra.getProducto(),
            compra.getPrecio(),
            compra.getCantidad(),
            compra.getDescuento(),  
            compra.getTotal()    
        };

        ventanaCompras.modeloTabla.addRow(fila);
    }
    ventanaCompras.setVisible(true);
}

    public void limpiar() {
        vista.txtNombre.setText("");
        vista.txtApellido.setText ("");
        vista.txtEdad.setText("");
        vista.txtTelefono.setText("");
        vista.txtTipo.setText("");
        vista.txtProducto.setText("");
        vista.txtPrecio.setText("");
        vista.txtCantidad.setText("");
        vista.lblResultado.setText("");
        usuarioDAO.limpiar();
        compraDAO.limpiar();
    }
}
