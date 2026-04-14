package com.marcosmoreira.appdemo.modules.entrega;

import java.time.LocalDate;

public class EntregaFilters {

    private String searchText;
    private String estado = "Todos";
    private String tecnico = "Todos";
    private String sucursal = "Todas";
    private LocalDate fecha;
    private boolean soloListosParaEntrega;

    public String getSearchText() { return searchText; }
    public void setSearchText(String searchText) { this.searchText = searchText; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getTecnico() { return tecnico; }
    public void setTecnico(String tecnico) { this.tecnico = tecnico; }

    public String getSucursal() { return sucursal; }
    public void setSucursal(String sucursal) { this.sucursal = sucursal; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public boolean isSoloListosParaEntrega() { return soloListosParaEntrega; }
    public void setSoloListosParaEntrega(boolean soloListosParaEntrega) { this.soloListosParaEntrega = soloListosParaEntrega; }

    public void clear() {
        searchText = null; estado = "Todos"; tecnico = "Todos";
        sucursal = "Todas"; fecha = null; soloListosParaEntrega = false;
    }
}
