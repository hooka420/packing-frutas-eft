/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import DAO.LoteFrutaDAOMySQL;
import DAO.PersistenciaException;
import java.util.ArrayList;
import model.FrutaEmbalada;
import model.FrutaFresca;
import model.LoteFruta;

public class LoteFrutaController {

    LoteFrutaDAOMySQL loteDAO = new LoteFrutaDAOMySQL();

    public void guardarLoteFresca(String tipoFruta, double kilos, double precio, boolean podrida, int idBodega) throws Exception {
        if (tipoFruta == null || tipoFruta.trim().isEmpty()) {
            throw new Exception("Ingrese el tipo de fruta.");
        }
        if (kilos <= 0 || precio <= 0) {
            throw new Exception("Los kilos y el precio deben ser mayores a 0.");
        }
        FrutaFresca f = new FrutaFresca();
        f.setTipo_fruta(tipoFruta.trim());
        f.setKilo(kilos);
        f.setPrecio(precio);
        f.setPodrida(podrida);
        f.setId_bodegas(idBodega);
        loteDAO.insertar(f);
    }

    public void guardarLoteEmbalada(String tipoFruta, double kilos, double precio, int cantidadCajas, int idBodega) throws Exception {
        if (tipoFruta == null || tipoFruta.trim().isEmpty()) {
            throw new Exception("Ingrese el tipo de fruta.");
        }
        if (kilos <= 0 || precio <= 0 || cantidadCajas <= 0) {
            throw new Exception("Kilos, precio y cantidad de cajas deben ser mayores a 0.");
        }
        FrutaEmbalada e = new FrutaEmbalada();
        e.setTipo_fruta(tipoFruta.trim());
        e.setKilo(kilos);
        e.setPrecio(precio);
        e.setCantidad_cajas(cantidadCajas);
        e.setId_bodegas(idBodega);
        loteDAO.insertar(e);
    }

    public void eliminarLote(int idLote) throws Exception {
        if (idLote <= 0) {
            throw new Exception("Seleccione un lote para eliminar.");
        }
        loteDAO.eliminar(idLote);
    }

    public ArrayList<LoteFruta> listarLotes() throws PersistenciaException {
        return loteDAO.listar();
    }
}
