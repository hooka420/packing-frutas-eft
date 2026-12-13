/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import DAO.LoteFrutaDAOMySQL;
import DAO.PersistenciaException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.FrutaEmbalada;
import model.FrutaFresca;
import model.LoteFruta;

public class LoteFrutaController {

    LoteFrutaDAOMySQL loteDAO = new LoteFrutaDAOMySQL();

    public void guardarLoteFresca(String tipoFruta, double kilos, double precio, boolean podrida, int idBodega) {
        try {
            if (tipoFruta == null || tipoFruta.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingrese el tipo de fruta.");
            } else if (kilos <= 0 || precio <= 0) {
                JOptionPane.showMessageDialog(null, "Los kilos y el precio deben ser mayores a 0.");
            } else {
                FrutaFresca f = new FrutaFresca();
                f.setTipo_fruta(tipoFruta.trim());
                f.setKilo(kilos);
                f.setPrecio(precio);
                f.setPodrida(podrida);
                f.setId_bodegas(idBodega);
                loteDAO.insertar(f);
                JOptionPane.showMessageDialog(null, "Lote de fruta fresca guardado.");
            }
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar lote: " + e.getMessage());
        }
    }

    public void guardarLoteEmbalada(String tipoFruta, double kilos, double precio, int cantidadCajas, int idBodega) {
        try {
            if (tipoFruta == null || tipoFruta.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingrese el tipo de fruta.");
            } else if (kilos <= 0 || precio <= 0 || cantidadCajas <= 0) {
                JOptionPane.showMessageDialog(null, "Kilos, precio y cajas deben ser mayores a 0.");
            } else {
                FrutaEmbalada e = new FrutaEmbalada();
                e.setTipo_fruta(tipoFruta.trim());
                e.setKilo(kilos);
                e.setPrecio(precio);
                e.setCantidad_cajas(cantidadCajas);
                e.setId_bodegas(idBodega);
                loteDAO.insertar(e);
                JOptionPane.showMessageDialog(null, "Lote de fruta embalada guardado.");
            }
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar lote: " + e.getMessage());
        }
    }

    public void eliminarLote(int idLote) {
        try {
            if (idLote <= 0) {
                JOptionPane.showMessageDialog(null, "Seleccione un lote para eliminar.");
            } else {
                loteDAO.eliminar(idLote);
                JOptionPane.showMessageDialog(null, "Lote eliminado.");
            }
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar lote: " + e.getMessage());
        }
    }

    public ArrayList<LoteFruta> listarLotes() {
        try {
            return loteDAO.listar();
        } catch (PersistenciaException e) {
            JOptionPane.showMessageDialog(null, "Error al listar lotes: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public boolean estaPodrida(LoteFruta lote) {
    if (lote.getCategoria().equals("Fresca")) {
        return ((FrutaFresca) lote).isPodrida();
    }
    return false;
    }
    
    public void actualizarLoteFresca(int id, String tipoFruta, double kilos, double precio, boolean podrida, int idBodega) {
    try {
        FrutaFresca f = new FrutaFresca();
        f.setId_lote(id);
        f.setTipo_fruta(tipoFruta);
        f.setKilo(kilos);
        f.setPrecio(precio);
        f.setPodrida(podrida);
        f.setId_bodegas(idBodega);
        loteDAO.actualizar(f);
        JOptionPane.showMessageDialog(null, "Lote actualizado.");
    } catch (PersistenciaException e) {
        JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage());
    }
}
}
