/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Gamer
 */
public class FrutaFresca extends LoteFruta implements Descuento{
    
   private boolean podrida;

    public FrutaFresca() {
    }
    
    public FrutaFresca(boolean podrida) {
        this.podrida = podrida;
    }

    public FrutaFresca(boolean podrida, int id_lote, String tipo_fruta, double kilo, double precio) {
        super(id_lote, tipo_fruta, kilo, precio);
        this.podrida = podrida;
    }

    public boolean isPodrida() {
        return podrida;
    }

    public void setPodrida(boolean podrida) {
        this.podrida = podrida;
    }

    @Override
    public String toString() {
        return super.toString()+"FrutaFresca{" + "podrida=" + podrida + '}';
    }
    
    
    @Override
    public String getCategoria() {
        return "Fresca";
    }

    @Override
    public double calcularDesc() {
        if (podrida) {
            return super.calcularValorTotal() * 0.70;   // descuenta 70%
        }
        return 0;
    }

    @Override
    public double calcularValorTotal() {
        return super.calcularValorTotal() - calcularDesc();
    }

   
    
}
