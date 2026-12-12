/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Gamer
 */
public class Camion {
    private int id_camion;
    private String patente;
    private double capacidad_toneladas;
    private String destino;
    private String estado_envio; // pa ver si estan "En patio", "En ruta", "Entregado"
    private int id_lote;

    public Camion() {
    }

    public Camion(int id_camion, String patente, double capacidad_toneladas, String destino, String estado_envio, int id_lote) {
        this.id_camion = id_camion;
        this.patente = patente;
        this.capacidad_toneladas = capacidad_toneladas;
        this.destino = destino;
        this.estado_envio = estado_envio;
        this.id_lote = id_lote;
    }

    public int getId_camion() {
        return id_camion;
    }

    public void setId_camion(int id_camion) {
        this.id_camion = id_camion;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public double getCapacidad_toneladas() {
        return capacidad_toneladas;
    }

    public void setCapacidad_toneladas(double capacidad_toneladas) {
        this.capacidad_toneladas = capacidad_toneladas;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getEstado_envio() {
        return estado_envio;
    }

    public void setEstado_envio(String estado_envio) {
        this.estado_envio = estado_envio;
    }

    public int getId_lote() {
        return id_lote;
    }

    public void setId_lote(int id_lote) {
        this.id_lote = id_lote;
    }

    @Override
    public String toString() {
        return "Camion{" + "id_camion=" + id_camion + ", patente=" + patente + 
                ", capacidad_toneladas=" + capacidad_toneladas + ", destino=" 
                + destino + ", estado_envio=" + estado_envio + ", id_lote=" + id_lote + '}';
    }
    
    
    
}
