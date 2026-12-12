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
import model.Envio;
/**
 *
 * @author Gamer
 */
public class EnvioDAOMySQL implements EnvioDAO {

    @Override
    public void insertar(Envio envio) throws PersistenciaException {
        String sql = "INSERT INTO envio (destino, id_lote) VALUES (?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, envio.getDestino());
            ps.setInt(2, envio.getId_lote());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar envio: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Envio envio) throws PersistenciaException {
        String sql = "UPDATE envio SET destino = ?, id_lote = ? WHERE id_envio = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, envio.getDestino());
            ps.setInt(2, envio.getId_lote());
            ps.setInt(3, envio.getId_envio());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar envio: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id_envio) throws PersistenciaException {
        String sql = "DELETE FROM envio WHERE id_envio = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_envio);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar envio: " + e.getMessage(), e);
        }
    }

    @Override
    public Envio buscarPorId(int id_envio) throws PersistenciaException {
        String sql = "SELECT id_envio, destino, id_lote FROM envio WHERE id_envio = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id_envio);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Envio en = new Envio();
                    en.setId_envio(rs.getInt("id_envio"));
                    en.setDestino(rs.getString("destino"));
                    en.setId_lote(rs.getInt("id_lote"));
                    return en;
                }
            }
            return null;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar envio: " + e.getMessage(), e);
        }
    }

    @Override
    public ArrayList<Envio> listar() throws PersistenciaException {
        ArrayList<Envio> lista = new ArrayList<>();
        String sql = "SELECT id_envio, destino, id_lote FROM envio";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Envio en = new Envio();
                en.setId_envio(rs.getInt("id_envio"));
                en.setDestino(rs.getString("destino"));
                en.setId_lote(rs.getInt("id_lote"));
                lista.add(en);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar envios: " + e.getMessage(), e);
        }
    }
}
