package com.marcosmoreira.appdemo.modules.reparaciones;

import java.time.LocalDate;

public class ReparacionesFilters {

    private String searchText;
    private String estado = "Todos";
    private String prioridad = "Todas";
    private String tecnico = "Todos";
    private String sucursal = "Todas";
    private LocalDate fecha;
    private boolean soloBloqueadosOConRetraso;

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

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getTecnico() {
        return tecnico;
    }

    public void setTecnico(String tecnico) {
        this.tecnico = tecnico;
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

    public boolean isSoloBloqueadosOConRetraso() {
        return soloBloqueadosOConRetraso;
    }

    public void setSoloBloqueadosOConRetraso(boolean soloBloqueadosOConRetraso) {
        this.soloBloqueadosOConRetraso = soloBloqueadosOConRetraso;
    }

    public void clear() {
        searchText = null;
        estado = "Todos";
        prioridad = "Todas";
        tecnico = "Todos";
        sucursal = "Todas";
        fecha = null;
        soloBloqueadosOConRetraso = false;
    }
}
