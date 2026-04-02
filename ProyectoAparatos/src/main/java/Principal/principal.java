package Principal;

import vista.VentanaPrincipal;
import vista.VentanaLogin;
import controlador.Controlador;

public class principal {

    public static void main(String[] args) {

        VentanaLogin login = new VentanaLogin();
        VentanaPrincipal vista = new VentanaPrincipal();

        Controlador controlador = new Controlador(login, vista);

        controlador.iniciar();

        login.setVisible(true);
    }
}
