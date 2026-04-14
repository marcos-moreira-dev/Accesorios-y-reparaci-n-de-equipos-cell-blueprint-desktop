package com.marcosmoreira.appdemo.modules.recepcion;

import java.time.LocalDate;

public class RecepcionTecnicaFilters {

    private String searchText;
    private String estado = "Todos";
    private String prioridad = "Todas";
    private String recibidoPor = "Todos";
    private String sucursal = "Todas";
    private LocalDate fecha;
    private boolean soloPendientesRevision;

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

    public String getRecibidoPor() {
        return recibidoPor;
    }

    public void setRecibidoPor(String recibidoPor) {
        this.recibidoPor = recibidoPor;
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

    public boolean isSoloPendientesRevision() {
        return soloPendientesRevision;
    }

    public void setSoloPendientesRevision(boolean soloPendientesRevision) {
        this.soloPendientesRevision = soloPendientesRevision;
    }

    public void clear() {
        searchText = null;
        estado = "Todos";
        prioridad = "Todas";
        recibidoPor = "Todos";
        sucursal = "Todas";
        fecha = null;
        soloPendientesRevision = false;
    }
}
