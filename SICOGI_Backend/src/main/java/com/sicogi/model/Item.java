package com.sicogi.model;

import java.time.LocalDateTime;

/**
 * Entidad de modelo para la gestión de inventario/activos en SICOGI.
 * Cumple con los estándares de encapsulamiento y documentación de código.
 * 
 * @author Wilmer Andrés Madroñero López
 * @version 1.0
 */
public class Item {

    private String id;
    private String nombre;
    private String descripcion;
    private int cantidad;
    private LocalDateTime fechaCreacion;

    public Item() {
        this.fechaCreacion = LocalDateTime.now();
    }

    public Item(String id, String nombre, String descripcion, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.fechaCreacion = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
