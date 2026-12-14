/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import DAO.EnvioDAO;
import DAO.EnvioDAOMySQL;
import DAO.PersistenciaException;
import model.Envio;
import java.util.List;

public class Enviorepo {
    private final EnvioDAO dao;

    public Enviorepo() {
        this.dao = new EnvioDAOMySQL();
    }

    public void guardar(Envio envio) throws PersistenciaException {
        dao.insertar(envio);
    }

    public List<Envio> listar() throws PersistenciaException {
        return dao.listar();
    }

    public void actualizar(Envio envio) throws PersistenciaException {
        dao.actualizar(envio);
    }

    public void eliminar(int id) throws PersistenciaException {
        dao.eliminar(id);
    }
}
