/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import java.util.ArrayList;
import model.Envio;

public interface EnvioDAO {

    void insertar(Envio envio) throws PersistenciaException;

    void actualizar(Envio envio) throws PersistenciaException;

    void eliminar(int id_envio) throws PersistenciaException;

    Envio buscarPorId(int id_envio) throws PersistenciaException;

    ArrayList<Envio> listar() throws PersistenciaException;
}