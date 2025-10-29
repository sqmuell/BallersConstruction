package org.example.usuarios;

import org.example.modelos.Usuario;

public class Administrador extends Usuario {
    private String nivelAcceso;
    private String fechaRegistro;
    private String areaEncargada;
    private Integer cantidadUsuariosGestionados;
    private String permisosEspeciales;
    private Boolean accesoTotalSistema;
    private String horarioTrabajo;
    private String ultimaSesion;
    private String codigoEmpleado;
    private String observaciones;

    public Administrador() {
    }

    public Administrador(Integer id, String nombre, String apellido, String correo, String telefono, String direccion, String usuario, String contrasena, String rol, Boolean activo, String nivelAcceso, String fechaRegistro, String areaEncargada, Integer cantidadUsuariosGestionados, String permisosEspeciales, Boolean accesoTotalSistema, String horarioTrabajo, String ultimaSesion, String codigoEmpleado, String observaciones) {
        super(id, nombre, apellido, correo, telefono, direccion, usuario, contrasena, rol, activo);
        this.nivelAcceso = nivelAcceso;
        this.fechaRegistro = fechaRegistro;
        this.areaEncargada = areaEncargada;
        this.cantidadUsuariosGestionados = cantidadUsuariosGestionados;
        this.permisosEspeciales = permisosEspeciales;
        this.accesoTotalSistema = accesoTotalSistema;
        this.horarioTrabajo = horarioTrabajo;
        this.ultimaSesion = ultimaSesion;
        this.codigoEmpleado = codigoEmpleado;
        this.observaciones = observaciones;
    }

    public String getNivelAcceso() {
        return nivelAcceso;
    }

    public void setNivelAcceso(String nivelAcceso) {
        this.nivelAcceso = nivelAcceso;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getAreaEncargada() {
        return areaEncargada;
    }

    public void setAreaEncargada(String areaEncargada) {
        this.areaEncargada = areaEncargada;
    }

    public Integer getCantidadUsuariosGestionados() {
        return cantidadUsuariosGestionados;
    }

    public void setCantidadUsuariosGestionados(Integer cantidadUsuariosGestionados) {
        this.cantidadUsuariosGestionados = cantidadUsuariosGestionados;
    }

    public String getPermisosEspeciales() {
        return permisosEspeciales;
    }

    public void setPermisosEspeciales(String permisosEspeciales) {
        this.permisosEspeciales = permisosEspeciales;
    }

    public Boolean getAccesoTotalSistema() {
        return accesoTotalSistema;
    }

    public void setAccesoTotalSistema(Boolean accesoTotalSistema) {
        this.accesoTotalSistema = accesoTotalSistema;
    }

    public String getHorarioTrabajo() {
        return horarioTrabajo;
    }

    public void setHorarioTrabajo(String horarioTrabajo) {
        this.horarioTrabajo = horarioTrabajo;
    }

    public String getUltimaSesion() {
        return ultimaSesion;
    }

    public void setUltimaSesion(String ultimaSesion) {
        this.ultimaSesion = ultimaSesion;
    }

    public String getCodigoEmpleado() {
        return codigoEmpleado;
    }

    public void setCodigoEmpleado(String codigoEmpleado) {
        this.codigoEmpleado = codigoEmpleado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public String toString() {
        return "Administrador{" +
                "id=" + this.getId() +
                ", nombre='" + this.getNombre() +
                ", apellido='" + this.getApellido() +
                ", correo='" + this.getCorreo() +
                ", telefono='" + this.getTelefono() +
                ", direccion='" + this.getDireccion() +
                ", usuario='" + this.getUsuario() +
                ", contrasena='" + this.getContrasena() +
                ", rol='" + this.getRol() +
                ", activo=" + this.getActivo() +
                ", nivelAcceso='" + nivelAcceso +
                ", fechaRegistro='" + fechaRegistro +
                ", areaEncargada='" + areaEncargada +
                ", cantidadUsuariosGestionados=" + cantidadUsuariosGestionados +
                ", permisosEspeciales='" + permisosEspeciales +
                ", accesoTotalSistema=" + accesoTotalSistema +
                ", horarioTrabajo='" + horarioTrabajo +
                ", ultimaSesion='" + ultimaSesion +
                ", codigoEmpleado='" + codigoEmpleado +
                ", observaciones='" + observaciones +
                '}';
    }
}
