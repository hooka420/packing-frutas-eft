/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Gamer
 */
public abstract class LoteFruta {
    
    private int id_lote;
    private String tipo_fruta;
    private double kilo;
    private double precio;
    private int id_bodegas;
    
    public LoteFruta() {
    }

    public LoteFruta(int id_lote, String tipo_fruta, double kilo, double precio) {
        this.id_lote = id_lote;
        this.tipo_fruta = tipo_fruta;
        this.kilo = kilo;
        this.precio = precio;
    }

    public int getId_lote() {
        return id_lote;
    }

    public void setId_lote(int id_lote) {
        this.id_lote = id_lote;
    }

    public String getTipo_fruta() {
        return tipo_fruta;
    }

    public void setTipo_fruta(String tipo_fruta) {
        this.tipo_fruta = tipo_fruta;
    }

    public double getKilo() {
        return kilo;
    }

    public void setKilo(double kilo) {
        this.kilo = kilo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    public int getId_bodegas() {
        return id_bodegas;
    }

    public void setId_bodegas(int id_bodegas) {
        this.id_bodegas = id_bodegas;
    }
    
    @Override
    public String toString() {
        return "LoteFruta{" + "id_lote=" + id_lote + ", tipo_fruta=" + tipo_fruta + ", kilo=" + kilo + ", precio=" + precio + '}';
    }
    
    public double calcularValorTotal() {
        return kilo * precio;
    }
    
    public abstract String getCategoria();
    
    
    

    
}


