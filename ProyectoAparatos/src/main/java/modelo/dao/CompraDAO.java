package modelo.dao;

import modelo.dto.CompraDTO;
import java.util.ArrayList;

public class CompraDAO {

    private ArrayList<CompraDTO> listaCompras;

    public CompraDAO() {
        listaCompras = new ArrayList<>();
    }

    public void guardar(CompraDTO compra) {
        listaCompras.add(compra);
    }

    public ArrayList<CompraDTO> obtener() {
        return listaCompras;
    }
    
    public void limpiar() {
        listaCompras.clear();
    }
}