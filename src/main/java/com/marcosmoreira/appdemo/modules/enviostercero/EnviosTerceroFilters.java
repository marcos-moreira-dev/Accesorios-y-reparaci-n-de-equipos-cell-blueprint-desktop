package com.marcosmoreira.appdemo.modules.enviostercero;

import java.time.LocalDate;

public class EnviosTerceroFilters {

    private String searchText;
    private String estado = "Todos";
    private String tercero = "Todos";
    private String sucursal = "Todas";
    private LocalDate fecha;
    private boolean soloRetrasados;

    public String getSearchText() { return searchText; }
    public void setSearchText(String searchText) { this.searchText = searchText; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getTercero() { return tercero; }
    public void setTercero(String tercero) { this.tercero = tercero; }

    public String getSucursal() { return sucursal; }
    public void setSucursal(String sucursal) { this.sucursal = sucursal; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public boolean isSoloRetrasados() { return soloRetrasados; }
    public void setSoloRetrasados(boolean soloRetrasados) { this.soloRetrasados = soloRetrasados; }

    public void clear() {
        searchText = null; estado = "Todos"; tercero = "Todos";
        sucursal = "Todas"; fecha = null; soloRetrasados = false;
    }
}
