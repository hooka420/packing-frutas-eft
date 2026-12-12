/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import java.util.ArrayList;
import model.Camion;

/**
 * 
 *
 * @author Gamer
 */
public interface CamionDAO {

    void insertar(Camion camion) throws PersistenciaException;

    void actualizar(Camion camion) throws PersistenciaException;

    void eliminar(int id_camion) throws PersistenciaException;

    Camion buscarPorId(int id_camion) throws PersistenciaException;

    ArrayList<Camion> listar() throws PersistenciaException;

}
