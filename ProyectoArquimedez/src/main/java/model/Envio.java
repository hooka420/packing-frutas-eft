/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Gamer
 */
public class Envio {
    private int id_envio;
    private String destino;
    private int id_lote;

    public Envio() {
    }

    public Envio(int id_envio, String destino, int id_lote) {
        this.id_envio = id_envio;
        this.destino = destino;
        this.id_lote = id_lote;
    }

    public int getId_envio() {
        return id_envio;
    }

    public void setId_envio(int id_envio) {
        this.id_envio = id_envio;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public int getId_lote() {
        return id_lote;
    }

    public void setId_lote(int id_lote) {
        this.id_lote = id_lote;
    }

    @Override
    public String toString() {
        return "Envio{" + "id_envio=" + id_envio + ", destino=" + destino + ", id_lote=" + id_lote + '}';
    }
    
    
    
}
