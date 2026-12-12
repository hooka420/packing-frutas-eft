/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import DAO.EnvioDAOMySQL;
import DAO.PersistenciaException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Envio;

public class EnvioController {

    EnvioDAOMySQL envioDAO = new EnvioDAOMySQL();

    public void guardarEnvio(String destino, int idLote) {
        try {
            if (destino == null || destino.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "El destino es obligatorio.");
            } else if (idLote <= 0) {
                JOptionPane.showMessageDialog(null, "Debe seleccionar un lote valido.");
            } else {
                Envio en = new Envio();
                en.setDestino(destino.trim());
                en.setId_lote(idLote);
                envioDAO.insertar(en);
                JOptionPane.showMessageDialog(null, "Envio registrado con exito.");
            }
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar envio: " + e.getMessage());
        }
    }

    public void actualizarEnvio(int idEnvio, String destino, int idLote) {
        try {
            if (idEnvio <= 0) {
                JOptionPane.showMessageDialog(null, "Seleccione un envio de la tabla.");
            } else if (destino == null || destino.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "El destino es obligatorio.");
            } else {
                Envio en = new Envio();
                en.setId_envio(idEnvio);
                en.setDestino(destino.trim());
                en.setId_lote(idLote);
                envioDAO.actualizar(en);
                JOptionPane.showMessageDialog(null, "Envio actualizado con exito.");
            }
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar envio: " + e.getMessage());
        }
    }

    public void eliminarEnvio(int idEnvio) {
        try {
            if (idEnvio <= 0) {
                JOptionPane.showMessageDialog(null, "Seleccione un envio para eliminar.");
            } else {
                envioDAO.eliminar(idEnvio);
                JOptionPane.showMessageDialog(null, "Envio eliminado.");
            }
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar envio: " + e.getMessage());
        }
    }

    public ArrayList<Envio> listarEnvios() {
        try {
            return envioDAO.listar();
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al listar envios: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
