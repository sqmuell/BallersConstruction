package org.example.usuarios;

import org.example.modelos.Usuario;

public class Empleado extends Usuario {
    private String cargo;
    private Double salario;
    private String tipoContrato;
    private String fechaIngreso;
    private String area;
    private String nivelEstudio;
    private Integer experienciaAnios;
    private String jefeInmediato;
    private String horario;
    private String eps;

    public Empleado() {
    }

    public Empleado(Integer id, String nombre, String apellido, String correo, String telefono, String direccion, String usuario, String contrasena, String rol, Boolean activo, String cargo, Double salario, String tipoContrato, String fechaIngreso, String area, String nivelEstudio, Integer experienciaAnios, String jefeInmediato, String horario, String eps) {
        super(id, nombre, apellido, correo, telefono, direccion, usuario, contrasena, rol, activo);
        this.cargo = cargo;
        this.salario = salario;
        this.tipoContrato = tipoContrato;
        this.fechaIngreso = fechaIngreso;
        this.area = area;
        this.nivelEstudio = nivelEstudio;
        this.experienciaAnios = experienciaAnios;
        this.jefeInmediato = jefeInmediato;
        this.horario = horario;
        this.eps = eps;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getNivelEstudio() {
        return nivelEstudio;
    }

    public void setNivelEstudio(String nivelEstudio) {
        this.nivelEstudio = nivelEstudio;
    }

    public Integer getExperienciaAnios() {
        return experienciaAnios;
    }

    public void setExperienciaAnios(Integer experienciaAnios) {
        this.experienciaAnios = experienciaAnios;
    }

    public String getJefeInmediato() {
        return jefeInmediato;
    }

    public void setJefeInmediato(String jefeInmediato) {
        this.jefeInmediato = jefeInmediato;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getEps() {
        return eps;
    }

    public void setEps(String eps) {
        this.eps = eps;
    }

    @Override
    public String toString() {
        return "Empleado{" +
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
                ", cargo='" + cargo +
                ", salario=" + salario +
                ", tipoContrato='" + tipoContrato +
                ", fechaIngreso='" + fechaIngreso +
                ", area='" + area +
                ", nivelEstudio='" + nivelEstudio +
                ", experienciaAnios=" + experienciaAnios +
                ", jefeInmediato='" + jefeInmediato +
                ", horario='" + horario +
                ", eps='" + eps +
                '}';
    }
}
