package modelo.dao;

import modelo.dto.UsuarioDTO;
import java.util.ArrayList;

public class UsuarioDAO {

    private ArrayList<UsuarioDTO> listaUsuarios;

    public UsuarioDAO() {
        listaUsuarios = new ArrayList<>();
    }

    public void guardar(UsuarioDTO usuario) {
        listaUsuarios.add(usuario);
    }

    public ArrayList<UsuarioDTO> obtener() {
        return listaUsuarios;
    }

    public void limpiar() {
        listaUsuarios.clear();
    }
}