package com.marcosmoreira.appdemo.modules.clientes;

import java.time.LocalDate;

public class ClientesFilters {

    private String searchText;
    private String canal = "Todos";
    private String sucursal = "Todas";
    private LocalDate fecha;

    public String getSearchText() { return searchText; }
    public void setSearchText(String searchText) { this.searchText = searchText; }
    public String getCanal() { return canal; }
    public void setCanal(String canal) { this.canal = canal; }
    public String getSucursal() { return sucursal; }
    public void setSucursal(String sucursal) { this.sucursal = sucursal; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public void clear() { searchText = null; canal = "Todos"; sucursal = "Todas"; fecha = null; }
}
