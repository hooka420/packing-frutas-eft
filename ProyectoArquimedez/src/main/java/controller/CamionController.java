/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import DAO.CamionDAOMySQL;
import DAO.PersistenciaException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Camion;

public class CamionController {

    CamionDAOMySQL camionDAO = new CamionDAOMySQL();

    public void guardarCamion(String patente, double capacidad, String destino, String estado, int idLote) {
        try {
            if (patente == null || patente.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "La patente es obligatoria.");
            } else if (capacidad <= 0) {
                JOptionPane.showMessageDialog(null, "La capacidad debe ser mayor a 0.");
            } else {
                Camion c = new Camion();
                c.setPatente(patente.trim().toUpperCase());
                c.setCapacidad_toneladas(capacidad);
                c.setDestino(destino);
                c.setEstado_envio(estado);
                c.setId_lote(idLote);
                camionDAO.insertar(c);
                JOptionPane.showMessageDialog(null, "Camion guardado con exito.");
            }
            
        } catch(PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar camion: " + e.getMessage());
        }
    }

    public void actualizarCamion(int idCamion, String patente, double capacidad, String destino, String estado, int idLote) {
        try {
            if (idCamion <= 0) {
                JOptionPane.showMessageDialog(null, "Seleccione un camion de la tabla.");
            } else if (patente == null || patente.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "La patente es obligatoria.");
            } else {
                Camion c = new Camion();
                c.setId_camion(idCamion);
                c.setPatente(patente.trim().toUpperCase());
                c.setCapacidad_toneladas(capacidad);
                c.setDestino(destino);
                c.setEstado_envio(estado);
                c.setId_lote(idLote);
                camionDAO.actualizar(c);
                JOptionPane.showMessageDialog(null, "Camion actualizado con exito.");
            }
            
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar camion: " + e.getMessage());
        }
    }

    public void eliminarCamion(int idCamion) {
        try {
            if (idCamion <= 0) {
                JOptionPane.showMessageDialog(null, "Seleccione un camion para eliminar.");
            } else {
                camionDAO.eliminar(idCamion);
                JOptionPane.showMessageDialog(null, "Camion eliminado.");
            }
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar camion: " + e.getMessage());
        }
    }

    public ArrayList<Camion> listarCamiones() {
        try {
            return camionDAO.listar();
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al listar camiones: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
