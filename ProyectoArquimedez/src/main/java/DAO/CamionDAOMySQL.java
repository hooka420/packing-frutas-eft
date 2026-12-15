/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import model.Camion;
/**
 *
 * @author Gamer
 */
public class CamionDAOMySQL implements CamionDAO{
    
    @Override
    public void insertar(Camion camion) throws PersistenciaException {
        String sql = "INSERT INTO camiones (patente, capacidad_toneladas, destino, estado_envio, id_lote) VALUES (?, ?, ?, ?, ?)";
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, camion.getPatente());
            ps.setDouble(2, camion.getCapacidad_toneladas());
            ps.setString(3, camion.getDestino());
            ps.setString(4, camion.getEstado_envio() != null ? camion.getEstado_envio() : "En patio");

            if (camion.getId_lote() > 0) {
                ps.setInt(5, camion.getId_lote());
            } else {
                ps.setNull(5, Types.INTEGER);
            }

            ps.executeUpdate();
            
        } catch(SQLException e) {
            throw new PersistenciaException("Error al insertar camion: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Camion camion) throws PersistenciaException {
        String sql = "UPDATE camiones SET patente = ?, capacidad_toneladas = ?, destino = ?, estado_envio = ?, id_lote = ? WHERE id_camion = ?";
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, camion.getPatente());
            ps.setDouble(2, camion.getCapacidad_toneladas());
            ps.setString(3, camion.getDestino());
            ps.setString(4, camion.getEstado_envio());

            if (camion.getId_lote() > 0) {
                ps.setInt(5, camion.getId_lote());
            } else {
                ps.setNull(5, Types.INTEGER);
            }

            ps.setInt(6, camion.getId_camion());
            ps.executeUpdate();
            
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar camion: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id_camion) throws PersistenciaException {
        String sql = "DELETE FROM camiones WHERE id_camion = ?";
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_camion);
            ps.executeUpdate();
            
        } catch(SQLException e) {
            throw new PersistenciaException("Error al eliminar camion: " + e.getMessage(), e);
        }
    }

    @Override
    public Camion buscarPorId(int id_camion) throws PersistenciaException {
        String sql = "SELECT id_camion, patente, capacidad_toneladas, destino, estado_envio, id_lote FROM camiones WHERE id_camion = ?";
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_camion);
            try(ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Camion c = new Camion();
                    c.setId_camion(rs.getInt("id_camion"));
                    c.setPatente(rs.getString("patente"));
                    c.setCapacidad_toneladas(rs.getDouble("capacidad_toneladas"));
                    c.setDestino(rs.getString("destino"));
                    c.setEstado_envio(rs.getString("estado_envio"));
                    c.setId_lote(rs.getInt("id_lote"));
                    return c;
                }
            }
            return null;
            
        } catch(SQLException e) {
            throw new PersistenciaException("Error al buscar camion: " + e.getMessage(), e);
        }
    }

    @Override
    public ArrayList<Camion> listar() throws PersistenciaException {
        ArrayList<Camion> lista = new ArrayList<>();
        String sql = "SELECT id_camion, patente, capacidad_toneladas, destino, estado_envio, id_lote FROM camiones ORDER BY id_camion ASC";
        try(Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Camion c = new Camion();
                c.setId_camion(rs.getInt("id_camion"));
                c.setPatente(rs.getString("patente"));
                c.setCapacidad_toneladas(rs.getDouble("capacidad_toneladas"));
                c.setDestino(rs.getString("destino"));
                c.setEstado_envio(rs.getString("estado_envio"));
                c.setId_lote(rs.getInt("id_lote"));
                lista.add(c);
            }
            return lista;
            
        } catch(SQLException e) {
            throw new PersistenciaException("Error al listar camiones: " + e.getMessage(), e);
        }
    }
}
