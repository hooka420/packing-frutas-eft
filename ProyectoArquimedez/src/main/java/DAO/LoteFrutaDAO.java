/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

/**
 *
 * @author Gamer
 */
import java.util.ArrayList;
import model.LoteFruta;

public interface LoteFrutaDAO {

    void insertar(LoteFruta lote) throws PersistenciaException;

    ArrayList<LoteFruta> listar() throws PersistenciaException;

    void actualizar(LoteFruta lote) throws PersistenciaException;

    void eliminar(int idLote) throws PersistenciaException;
}
