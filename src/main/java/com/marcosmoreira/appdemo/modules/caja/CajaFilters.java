package com.marcosmoreira.appdemo.modules.caja;

import java.time.LocalDate;

public class CajaFilters {

    private String searchText;
    private String estado = "Todos";
    private String tipo = "Todos";
    private String formaPago = "Todas";
    private String sucursal = "Todas";
    private LocalDate fecha;
    private boolean soloConSaldoOBloqueo;

    public String getSearchText() { return searchText; }
    public void setSearchText(String searchText) { this.searchText = searchText; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getFormaPago() { return formaPago; }
    public void setFormaPago(String formaPago) { this.formaPago = formaPago; }
    public String getSucursal() { return sucursal; }
    public void setSucursal(String sucursal) { this.sucursal = sucursal; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public boolean isSoloConSaldoOBloqueo() { return soloConSaldoOBloqueo; }
    public void setSoloConSaldoOBloqueo(boolean soloConSaldoOBloqueo) { this.soloConSaldoOBloqueo = soloConSaldoOBloqueo; }
    public void clear() {
        searchText = null; estado = "Todos"; tipo = "Todos";
        formaPago = "Todas"; sucursal = "Todas"; fecha = null; soloConSaldoOBloqueo = false;
    }
}
