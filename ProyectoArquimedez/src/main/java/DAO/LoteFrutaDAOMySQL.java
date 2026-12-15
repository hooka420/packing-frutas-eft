/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author Gamer
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import model.FrutaEmbalada;
import model.FrutaFresca;
import model.LoteFruta;

public class LoteFrutaDAOMySQL implements LoteFrutaDAO {

    
    @Override
    public void insertar(LoteFruta lote) throws PersistenciaException {
        String sql = "INSERT INTO lotes_fruta (tipo_fruta, kilos, precio, categoria, podrida, costo_cajas, id_bodegas) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, lote.getTipo_fruta());
            ps.setDouble(2, lote.getKilo());
            ps.setDouble(3, lote.getPrecio());
            ps.setString(4, lote.getCategoria());

            if (lote.getCategoria().equals("Embalada")) {
                FrutaEmbalada embalada = (FrutaEmbalada) lote;
                ps.setBoolean(5, false);
                ps.setDouble(6, embalada.getCantidad_cajas() * embalada.getValorcaja());
            } else {
                FrutaFresca fresca = (FrutaFresca) lote;
                ps.setBoolean(5, fresca.isPodrida());
                ps.setDouble(6, 0.0);
            }

            ps.setInt(7, lote.getId_bodegas());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al guardar el lote en la base de datos.", e);
        }
    }

    @Override
    public ArrayList<LoteFruta> listar() throws PersistenciaException {
        ArrayList<LoteFruta> lotes = new ArrayList<>();
        String sql = "SELECT id_lote, tipo_fruta, kilos, precio, categoria, podrida, costo_cajas, id_bodegas "
                   + "FROM lotes_fruta ORDER BY id_lote DESC";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String categoria = rs.getString("categoria");
                LoteFruta lote;

                if (categoria.equals("Embalada")) {
                double valor = rs.getDouble("precio");
                int cajas = (int) (rs.getDouble("costo_cajas") / valor);
                lote = new FrutaEmbalada(cajas, valor);
                }else{
                    FrutaFresca fresca = new FrutaFresca();
                    fresca.setPodrida(rs.getBoolean("podrida"));
                    lote = fresca;
                }

                lote.setId_lote(rs.getInt("id_lote"));
                lote.setTipo_fruta(rs.getString("tipo_fruta"));
                lote.setKilo(rs.getDouble("kilos"));
                lote.setPrecio(rs.getDouble("precio"));
                lote.setId_bodegas(rs.getInt("id_bodegas"));
                lotes.add(lote);
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al obtener la lista de lotes.", e);
        }
        return lotes;
    }

    @Override
    public void actualizar(LoteFruta f) throws PersistenciaException {
        String sql = "UPDATE lotes_fruta SET tipo_fruta = ?, kilos = ?, precio = ? WHERE id_lote = ?";

        try (Connection con = Conexion.conectar(); // usa tu método de conexión actual
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, f.getTipo_fruta());
            ps.setDouble(2, f.getKilo());
            ps.setDouble(3, f.getPrecio());
            ps.setInt(4, f.getId_lote());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new PersistenciaException("No se encontró ningún lote con el ID " + f.getId_lote());
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error en BD al actualizar lote: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int idLote) throws PersistenciaException {
        String sql = "DELETE FROM lotes_fruta WHERE id_lote = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idLote);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar el lote.", e);
        }
    }
    public String buscarPorId(int id) throws PersistenciaException {
    String sql = "SELECT * FROM lotes_fruta WHERE id_lote = ?";

    try (Connection con = Conexion.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (!rs.next()) {
            return "No existe ese ID";
        }

        LoteFruta lote;
        if (rs.getString("categoria").equals("Embalada")) {
           double valor = rs.getDouble("precio");
            int cajas = (int) (rs.getDouble("costo_cajas") / valor);
            lote = new FrutaEmbalada(cajas, valor);
        } else {
            FrutaFresca fresca = new FrutaFresca();
            fresca.setPodrida(rs.getBoolean("podrida"));
            lote = fresca;
        }
        lote.setKilo(rs.getDouble("kilos"));
        lote.setPrecio(rs.getDouble("precio"));

        return rs.getString("tipo_fruta") + " - " + lote.getKilo()
                + " kg - Total: $" + lote.calcularValorTotal()
                + " - " + lote.getCategoria();

    } catch (SQLException e) {
        throw new PersistenciaException("Error al buscar el lote.", e);
    }
    }
    

    
    public ArrayList<String> nombresBodegas() throws PersistenciaException {
    ArrayList<String> nombres = new ArrayList<>();
    try (Connection con = Conexion.conectar();
         PreparedStatement ps = con.prepareStatement("SELECT nombre FROM bodegas");
         ResultSet rs = ps.executeQuery()) {
        while (rs.next()) {
            nombres.add(rs.getString("nombre"));
        }
        return nombres;
    } catch (SQLException e) {
        throw new PersistenciaException("Error al listar bodegas.", e);
    }
}

    public int idBodega(String nombre) throws PersistenciaException {
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement("SELECT id_bodegas FROM bodegas WHERE nombre = ?")) {
            ps.setString(1, nombre);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getInt("id_bodegas") : 0;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar la bodega.", e);
        }
    }

    public String nombreBodega(int id) throws PersistenciaException {
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement("SELECT nombre FROM bodegas WHERE id_bodegas = ?")) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getString("nombre") : "Sin bodega";
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar la bodega.", e);
        }
}
}
