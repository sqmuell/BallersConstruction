package org.example.usuarios;

import org.example.modelos.Usuario;

public class Gerente extends Usuario {
    private String area;                 // Proyectos, Finanzas, Operaciones
    private String nivelJerarquico;      //  General, Regional, de Obra
    private Integer proyectosSupervisados;
    private Double presupuestoAsignado;
    private String fechaInicioCargo;
    private String tipoContrato;         // Fijo, Indefinido, etc.
    private String departamento;         // Dependencia
    private String sede;                 // Ciudad o ubicación
    private String horarioTrabajo;
    private Boolean disponibleViajes;

    public Gerente() {
    }

    public Gerente(Integer id, String nombre, String apellido, String correo, String telefono, String direccion, String usuario, String contrasena, String rol, Boolean activo, String area, String nivelJerarquico, Integer proyectosSupervisados, Double presupuestoAsignado, String fechaInicioCargo, String tipoContrato, String departamento, String sede, String horarioTrabajo, Boolean disponibleViajes) {
        super(id, nombre, apellido, correo, telefono, direccion, usuario, contrasena, rol, activo);
        this.area = area;
        this.nivelJerarquico = nivelJerarquico;
        this.proyectosSupervisados = proyectosSupervisados;
        this.presupuestoAsignado = presupuestoAsignado;
        this.fechaInicioCargo = fechaInicioCargo;
        this.tipoContrato = tipoContrato;
        this.departamento = departamento;
        this.sede = sede;
        this.horarioTrabajo = horarioTrabajo;
        this.disponibleViajes = disponibleViajes;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getNivelJerarquico() {
        return nivelJerarquico;
    }

    public void setNivelJerarquico(String nivelJerarquico) {
        this.nivelJerarquico = nivelJerarquico;
    }

    public Integer getProyectosSupervisados() {
        return proyectosSupervisados;
    }

    public void setProyectosSupervisados(Integer proyectosSupervisados) {
        this.proyectosSupervisados = proyectosSupervisados;
    }

    public Double getPresupuestoAsignado() {
        return presupuestoAsignado;
    }

    public void setPresupuestoAsignado(Double presupuestoAsignado) {
        this.presupuestoAsignado = presupuestoAsignado;
    }

    public String getFechaInicioCargo() {
        return fechaInicioCargo;
    }

    public void setFechaInicioCargo(String fechaInicioCargo) {
        this.fechaInicioCargo = fechaInicioCargo;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getSede() {
        return sede;
    }

    public void setSede(String sede) {
        this.sede = sede;
    }

    public String getHorarioTrabajo() {
        return horarioTrabajo;
    }

    public void setHorarioTrabajo(String horarioTrabajo) {
        this.horarioTrabajo = horarioTrabajo;
    }

    public Boolean getDisponibleViajes() {
        return disponibleViajes;
    }

    public void setDisponibleViajes(Boolean disponibleViajes) {
        this.disponibleViajes = disponibleViajes;
    }

    @Override
    public String toString() {
        return "Gerente{" +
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
                ", area='" + area +
                ", nivelJerarquico='" + nivelJerarquico +
                ", proyectosSupervisados=" + proyectosSupervisados +
                ", presupuestoAsignado=" + presupuestoAsignado +
                ", fechaInicioCargo='" + fechaInicioCargo +
                ", tipoContrato='" + tipoContrato +
                ", departamento='" + departamento +
                ", sede='" + sede +
                ", horarioTrabajo='" + horarioTrabajo +
                ", disponibleViajes=" + disponibleViajes +
                '}';
    }
}
