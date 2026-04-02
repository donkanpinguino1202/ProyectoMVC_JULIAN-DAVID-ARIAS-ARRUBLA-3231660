package modelo.dao;

import modelo.dto.LoginDTO;

public class LoginDAO {
    public LoginDTO validar(String usuario, String clave) {
        
        if (usuario.equals("Administrador") && clave.equals("ADM321")) {
            return new LoginDTO(usuario, clave, "ADMINISTRADOR");

        } else if (usuario.equals("Usuario") && clave.equals("US987")) {
            return new LoginDTO(usuario, clave, "USUARIO");
        }

        return null;
    }
}