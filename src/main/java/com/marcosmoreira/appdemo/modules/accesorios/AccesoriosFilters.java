package com.marcosmoreira.appdemo.modules.accesorios;

import java.time.LocalDate;

public class AccesoriosFilters {

    private String searchText;
    private String categoria = "Todas";
    private String variante = "Todas";
    private String estado = "Todos";
    private LocalDate fecha;

    public String getSearchText() { return searchText; }
    public void setSearchText(String searchText) { this.searchText = searchText; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getVariante() { return variante; }
    public void setVariante(String variante) { this.variante = variante; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public void clear() { searchText = null; categoria = "Todas"; variante = "Todas"; estado = "Todos"; fecha = null; }
}
