package com.marcosmoreira.appdemo.modules.notificaciones;

import java.time.LocalDate;

public class NotificacionesFilters {

    private String searchText;
    private String estado = "Todos";
    private String canal = "Todos";
    private String caso = "Todos";
    private LocalDate fecha;
    private boolean soloPendientes;

    public String getSearchText() { return searchText; }
    public void setSearchText(String searchText) { this.searchText = searchText; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getCanal() { return canal; }
    public void setCanal(String canal) { this.canal = canal; }

    public String getCaso() { return caso; }
    public void setCaso(String caso) { this.caso = caso; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public boolean isSoloPendientes() { return soloPendientes; }
    public void setSoloPendientes(boolean soloPendientes) { this.soloPendientes = soloPendientes; }

    public void clear() {
        searchText = null; estado = "Todos"; canal = "Todos";
        caso = "Todos"; fecha = null; soloPendientes = false;
    }
}
