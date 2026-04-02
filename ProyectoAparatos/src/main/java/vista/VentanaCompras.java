package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VentanaCompras extends JFrame {

    public JTable tablaCompras;
    public DefaultTableModel modeloTabla;

    public JButton btnCerrar;

    public VentanaCompras() {
        setTitle("Historial de Compras");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(null);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Apellido");
        modeloTabla.addColumn("Edad");
        modeloTabla.addColumn("Teléfono");
        modeloTabla.addColumn("Tipo");
        modeloTabla.addColumn("Producto");
        modeloTabla.addColumn("Precio");
        modeloTabla.addColumn("Cantidad");
        modeloTabla.addColumn("Descuento");
        modeloTabla.addColumn("Total Final");
        
        tablaCompras = new JTable(modeloTabla);

        JScrollPane scroll = new JScrollPane(tablaCompras);
        scroll.setBounds(20, 20, 750, 300);
        add(scroll);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(335, 330, 120, 30);
        add(btnCerrar);
    }
}