package com.marcosmoreira.appdemo.modules.diagnostico;

import java.time.LocalDate;

public class DiagnosticoFilters {

    private String searchText;
    private String estado = "Todos";
    private String prioridad = "Todas";
    private String tecnico = "Todos";
    private String sucursal = "Todas";
    private LocalDate fecha;
    private boolean soloPendientesAprobacion;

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

    public boolean isSoloPendientesAprobacion() {
        return soloPendientesAprobacion;
    }

    public void setSoloPendientesAprobacion(boolean soloPendientesAprobacion) {
        this.soloPendientesAprobacion = soloPendientesAprobacion;
    }

    public void clear() {
        searchText = null;
        estado = "Todos";
        prioridad = "Todas";
        tecnico = "Todos";
        sucursal = "Todas";
        fecha = null;
        soloPendientesAprobacion = false;
    }
}
