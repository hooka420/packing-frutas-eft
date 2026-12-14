/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import DAO.BodegaDAO;
import DAO.BodegaDAOMySQL;
import DAO.PersistenciaException;
import model.Bodega;
import java.util.List;

public class Bodegarepo {
    private final BodegaDAO dao;

    public Bodegarepo() {
        this.dao = new BodegaDAOMySQL();
    }

    public void guardar(Bodega bodega) throws PersistenciaException {
        dao.insertar(bodega);
    }

    public List<Bodega> listar() throws PersistenciaException {
        return dao.listar();
    }

    public void actualizar(Bodega bodega) throws PersistenciaException {
        dao.actualizar(bodega);
    }

    public void eliminar(int id) throws PersistenciaException {
        dao.eliminar(id);
    }
}
