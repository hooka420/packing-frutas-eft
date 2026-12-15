/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import DAO.BodegaDAOMySQL;
import DAO.PersistenciaException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.Bodega;

public class BodegaController {

    BodegaDAOMySQL bodegaDAO = new BodegaDAOMySQL();

    public void guardarBodega(String nombre) {
        try {
            if (nombre == null || nombre.trim().isEmpty()) {            
                JOptionPane.showMessageDialog(null, "El nombre de la bodega es obligatorio.");             
            } else {
                Bodega b = new Bodega();
                b.setNombre(nombre.trim());
                bodegaDAO.insertar(b);
                JOptionPane.showMessageDialog(null, "Bodega guardada con exito.");
            }
        } catch(PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar: " + e.getMessage());
        }
    }

    public void actualizarBodega(int id, String nombre) {
        try {
            if (id <= 0) { 
                JOptionPane.showMessageDialog(null, "Seleccione una bodega de la tabla."); 
            } else if (nombre == null || nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "El nombre de la bodega es obligatorio.");            
            } else {
                Bodega b = new Bodega(id, nombre.trim());
                bodegaDAO.actualizar(b);
                JOptionPane.showMessageDialog(null, "Bodega actualizada con exito.");
            }
            
        } catch(PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage());
        }
    }

    public void eliminarBodega(int id) {
        try {
            if (id <= 0) {
                JOptionPane.showMessageDialog(null, "Seleccione una bodega para eliminar.");
            } else {
                bodegaDAO.eliminar(id);
                JOptionPane.showMessageDialog(null, "Bodega eliminada con exito.");
            }
            
        } catch(PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
        }
    }

    public ArrayList<Bodega> listarBodegas() {
        try {
            return bodegaDAO.listar();
        } catch(PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al listar bodegas: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}