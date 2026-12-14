/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import DAO.LoteFrutaDAO;
import DAO.LoteFrutaDAOMySQL;
import DAO.PersistenciaException;
import model.LoteFruta;
import java.util.List;

public class LoteFrutarepo {
    private final LoteFrutaDAO dao;

    public LoteFrutarepo() {
        this.dao = new LoteFrutaDAOMySQL();
    }

    public void guardar(LoteFruta lote) throws PersistenciaException {
        dao.insertar(lote);
    }

    public List<LoteFruta> listar() throws PersistenciaException {
        return dao.listar();
    }

    public void actualizar(LoteFruta lote) throws PersistenciaException {
        dao.actualizar(lote);
    }

    public void eliminar(int id) throws PersistenciaException {
        dao.eliminar(id);
    }
}
