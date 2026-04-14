package com.marcosmoreira.appdemo.modules.inventario;

import java.time.LocalDate;

public class InventarioFilters {

    private String searchText;
    private String tipo = "Todos";
    private String estado = "Todos";
    private String ubicacion = "Todas";
    private LocalDate fecha;
    private boolean soloBajoStock;

    public String getSearchText() { return searchText; }
    public void setSearchText(String searchText) { this.searchText = searchText; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public boolean isSoloBajoStock() { return soloBajoStock; }
    public void setSoloBajoStock(boolean soloBajoStock) { this.soloBajoStock = soloBajoStock; }
    public void clear() { searchText = null; tipo = "Todos"; estado = "Todos"; ubicacion = "Todas"; fecha = null; soloBajoStock = false; }
}
