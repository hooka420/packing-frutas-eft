/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import DAO.CamionDAO;
import DAO.CamionDAOMySQL;
import DAO.PersistenciaException;
import model.Camion;
import java.util.List;

public class Camionrepo {
    private final CamionDAO dao;

    public Camionrepo() {
        this.dao = new CamionDAOMySQL();
    }

    public void guardar(Camion camion) throws PersistenciaException {
        dao.insertar(camion);
    }

    public List<Camion> listar() throws PersistenciaException {
        return dao.listar();
    }

    public void actualizar(Camion camion) throws PersistenciaException {
        dao.actualizar(camion);
    }

    public void eliminar(int id) throws PersistenciaException {
        dao.eliminar(id);
    }
}
