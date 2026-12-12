/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Gamer
 */
public class Bodega {
    private int id_bodegas;
    private String nombre;

    public Bodega() {
    }

    public Bodega(int id_bodegas, String nombre) {
        this.id_bodegas = id_bodegas;
        this.nombre = nombre;
    }

    public int getId_bodegas() {
        return id_bodegas;
    }

    public void setId_bodegas(int id_bodegas) {
        this.id_bodegas = id_bodegas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Bodega{" + "id_bodegas=" + id_bodegas + ", nombre=" + nombre + '}';
    }
    
    
    
}
