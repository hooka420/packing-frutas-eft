/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import java.util.ArrayList;
import model.Bodega;

public interface BodegaDAO {

    void insertar(Bodega bodega) throws PersistenciaException;

    void actualizar(Bodega bodega) throws PersistenciaException;

    void eliminar(int id_bodegas) throws PersistenciaException;

    Bodega buscarPorId(int id_bodegas) throws PersistenciaException;

    ArrayList<Bodega> listar() throws PersistenciaException;
}

