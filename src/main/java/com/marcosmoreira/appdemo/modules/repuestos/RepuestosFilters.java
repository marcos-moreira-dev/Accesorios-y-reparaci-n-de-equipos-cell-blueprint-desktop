package com.marcosmoreira.appdemo.modules.repuestos;

import java.time.LocalDate;

public class RepuestosFilters {

    private String searchText;
    private String estado = "Todos";
    private String categoria = "Todas";
    private String casoRelacionado = "Todos";
    private String sucursal = "Todas";
    private LocalDate fecha;
    private boolean soloFaltantesOBloqueantes;

    public String getSearchText() {
        return searchText;
    }

    public void setSearchText(String searchText) {
        this.searchText = searchText;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getCasoRelacionado() {
        return casoRelacionado;
    }

    public void setCasoRelacionado(String casoRelacionado) {
        this.casoRelacionado = casoRelacionado;
    }

    public String getSucursal() {
        return sucursal;
    }

    public void setSucursal(String sucursal) {
        this.sucursal = sucursal;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public boolean isSoloFaltantesOBloqueantes() {
        return soloFaltantesOBloqueantes;
    }

    public void setSoloFaltantesOBloqueantes(boolean soloFaltantesOBloqueantes) {
        this.soloFaltantesOBloqueantes = soloFaltantesOBloqueantes;
    }

    public void clear() {
        searchText = null;
        estado = "Todos";
        categoria = "Todas";
        casoRelacionado = "Todos";
        sucursal = "Todas";
        fecha = null;
        soloFaltantesOBloqueantes = false;
    }
}
