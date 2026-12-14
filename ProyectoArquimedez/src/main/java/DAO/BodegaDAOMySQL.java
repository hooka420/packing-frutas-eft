/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.Bodega;
/**
 *
 * @author Gamer
 */
public class BodegaDAOMySQL implements BodegaDAO {
   
    @Override
    public void insertar(Bodega bodega) throws PersistenciaException {
        String sql = "INSERT INTO bodegas (nombre) VALUES (?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bodega.getNombre());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar bodega: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Bodega bodega) throws PersistenciaException {
        String sql = "UPDATE bodegas SET nombre = ? WHERE id_bodegas = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bodega.getNombre());
            ps.setInt(2, bodega.getId_bodegas());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar bodega: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id_bodegas) throws PersistenciaException {
        String sql = "DELETE FROM bodegas WHERE id_bodegas = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_bodegas);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar bodega: " + e.getMessage(), e);
        }
    }

    @Override
    public Bodega buscarPorId(int id_bodegas) throws PersistenciaException {
        String sql = "SELECT id_bodegas, nombre FROM bodegas WHERE id_bodegas = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_bodegas);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Bodega b = new Bodega();
                    b.setId_bodegas(rs.getInt("id_bodegas"));
                    b.setNombre(rs.getString("nombre"));
                    return b;
                }
            }
            return null;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar bodega: " + e.getMessage(), e);
        }
    }

    @Override
    public ArrayList<Bodega> listar() throws PersistenciaException {
        ArrayList<Bodega> lista = new ArrayList<>();
        String sql = "SELECT id_bodegas, nombre FROM bodegas";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Bodega b = new Bodega();
                b.setId_bodegas(rs.getInt("id_bodegas"));
                b.setNombre(rs.getString("nombre"));
                lista.add(b);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar bodegas: " + e.getMessage(), e);
        }
    }
}
