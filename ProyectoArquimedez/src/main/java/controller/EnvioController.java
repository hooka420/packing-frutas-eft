/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import DAO.EnvioDAOMySQL;
import DAO.PersistenciaException;
import java.util.ArrayList;
import model.Envio;

public class EnvioController {

    EnvioDAOMySQL envioDAO = new EnvioDAOMySQL();

    public void guardarEnvio(String destino, int idLote) throws Exception {
        if (destino == null || destino.trim().isEmpty()) {
            throw new Exception("El destino es obligatorio.");
        }
        if (idLote <= 0) {
            throw new Exception("Debe seleccionar un lote valido.");
        }
        Envio en = new Envio();
        en.setDestino(destino.trim());
        en.setId_lote(idLote);
        envioDAO.insertar(en);
    }

    public void actualizarEnvio(int idEnvio, String destino, int idLote) throws Exception {
        if (idEnvio <= 0) {
            throw new Exception("Seleccione un envio de la tabla.");
        }
        if (destino == null || destino.trim().isEmpty()) {
            throw new Exception("El destino es obligatorio.");
        }
        if (idLote <= 0) {
            throw new Exception("Debe seleccionar un lote valido.");
        }
        Envio en = new Envio();
        en.setId_envio(idEnvio);
        en.setDestino(destino.trim());
        en.setId_lote(idLote);
        envioDAO.actualizar(en);
    }

    public void eliminarEnvio(int idEnvio) throws Exception {
        if (idEnvio <= 0) {
            throw new Exception("Seleccione un envio para eliminar.");
        }
        envioDAO.eliminar(idEnvio);
    }

    public ArrayList<Envio> listarEnvios() throws PersistenciaException {
        return envioDAO.listar();
    }
}
