/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import DAO.CamionDAOMySQL;
import DAO.PersistenciaException;
import java.util.ArrayList;
import model.Camion;

public class CamionController {

    CamionDAOMySQL camionDAO = new CamionDAOMySQL();

    public void guardarCamion(String patente, double capacidad, String destino, String estado, int idLote) throws Exception {
        if (patente == null || patente.trim().isEmpty()) {
            throw new Exception("La patente es obligatoria.");
        }
        if (capacidad <= 0) {
            throw new Exception("La capacidad debe ser mayor a 0.");
        }
        Camion c = new Camion();
        c.setPatente(patente.trim().toUpperCase());
        c.setCapacidad_toneladas(capacidad);
        c.setDestino(destino);
        c.setEstado_envio(estado);
        c.setId_lote(idLote);
        camionDAO.insertar(c);
    }

    public void actualizarCamion(int idCamion, String patente, double capacidad, String destino, String estado, int idLote) throws Exception {
        if (idCamion <= 0) {
            throw new Exception("Seleccione un camion de la tabla.");
        }
        if (patente == null || patente.trim().isEmpty()) {
            throw new Exception("La patente es obligatoria.");
        }
        Camion c = new Camion();
        c.setId_camion(idCamion);
        c.setPatente(patente.trim().toUpperCase());
        c.setCapacidad_toneladas(capacidad);
        c.setDestino(destino);
        c.setEstado_envio(estado);
        c.setId_lote(idLote);
        camionDAO.actualizar(c);
    }

    public void eliminarCamion(int idCamion) throws Exception {
        if (idCamion <= 0) {
            throw new Exception("Seleccione un camion para eliminar.");
        }
        camionDAO.eliminar(idCamion);
    }

    public ArrayList<Camion> listarCamiones() throws PersistenciaException {
        return camionDAO.listar();
    }
}
