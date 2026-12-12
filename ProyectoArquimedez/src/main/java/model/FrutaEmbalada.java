/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Gamer
 */
public class FrutaEmbalada extends LoteFruta{
    
    private int cantidad_cajas;
    private double valorcaja = 2000;

    public FrutaEmbalada() {
    }

    public FrutaEmbalada(int cantidad_cajas) {
        this.cantidad_cajas = cantidad_cajas;
    }

    public FrutaEmbalada(int cantidad_cajas, int id_lote, String tipo_fruta, double kilo, double precio) {
        super(id_lote, tipo_fruta, kilo, precio);
        this.cantidad_cajas = cantidad_cajas;
    }

    public int getCantidad_cajas() {
        return cantidad_cajas;
    }

    public void setCantidad_cajas(int cantidad_cajas) {
        this.cantidad_cajas = cantidad_cajas;
    }

    public double getValorcaja() {
        return valorcaja;
    }

    public void setValorcaja(double valorcaja) {
        this.valorcaja = valorcaja;
    }

    @Override
    public String toString() {
        return super.toString()+"FrutaEmbalada{" + "cantidad_cajas=" + cantidad_cajas + ", valorcaja=" + valorcaja + '}';
    }
    
    @Override
    public String getCategoria() {
        return "Embalada";
    }

    @Override
    public double calcularValorTotal() {
        return super.calcularValorTotal() + valorcaja;
    }
    
    
    
}
