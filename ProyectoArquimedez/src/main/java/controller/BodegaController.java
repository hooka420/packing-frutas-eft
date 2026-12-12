/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import DAO.BodegaDAOMySQL;
import DAO.PersistenciaException;
import java.util.ArrayList;
import model.Bodega;

public class BodegaController {

    BodegaDAOMySQL bodegaDAO = new BodegaDAOMySQL();

    public void guardarBodega(String nombre) throws Exception {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new Exception("El nombre de la bodega es obligatorio.");
        }
        Bodega b = new Bodega();
        b.setNombre(nombre.trim());
        bodegaDAO.insertar(b);
    }

    public void actualizarBodega(int id, String nombre) throws Exception {
        if (id <= 0) {
            throw new Exception("Seleccione una bodega de la tabla.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new Exception("El nombre de la bodega es obligatorio.");
        }
        Bodega b = new Bodega(id, nombre.trim());
        bodegaDAO.actualizar(b);
    }

    public void eliminarBodega(int id) throws Exception {
        if (id <= 0) {
            throw new Exception("Seleccione una bodega para eliminar.");
        }
        bodegaDAO.eliminar(id);
    }

    public ArrayList<Bodega> listarBodegas() throws PersistenciaException {
        return bodegaDAO.listar();
    }
}