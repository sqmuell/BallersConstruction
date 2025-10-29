package org.example.usuarios;

import org.example.modelos.Usuario;

public class Cliente extends Usuario {
    private String tipoDocumento;
    private String numeroDocumento;
    private String fechaRegistro;
    private String tipoCliente;
    private String proyectoInteresado;
    private Double presupuestoEstimado;
    private String formaPagoPreferida;
    private Boolean clienteFrecuente;
    private String estadoSolicitud;
    private String comentarios;

    public Cliente() {
    }

    public Cliente(Integer id, String nombre, String apellido, String correo, String telefono, String direccion, String usuario, String contrasena, String rol, Boolean activo, String tipoDocumento, String numeroDocumento, String fechaRegistro, String tipoCliente, String proyectoInteresado, Double presupuestoEstimado, String formaPagoPreferida, Boolean clienteFrecuente, String estadoSolicitud, String comentarios) {
        super(id, nombre, apellido, correo, telefono, direccion, usuario, contrasena, rol, activo);
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.fechaRegistro = fechaRegistro;
        this.tipoCliente = tipoCliente;
        this.proyectoInteresado = proyectoInteresado;
        this.presupuestoEstimado = presupuestoEstimado;
        this.formaPagoPreferida = formaPagoPreferida;
        this.clienteFrecuente = clienteFrecuente;
        this.estadoSolicitud = estadoSolicitud;
        this.comentarios = comentarios;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public String getProyectoInteresado() {
        return proyectoInteresado;
    }

    public void setProyectoInteresado(String proyectoInteresado) {
        this.proyectoInteresado = proyectoInteresado;
    }

    public Double getPresupuestoEstimado() {
        return presupuestoEstimado;
    }

    public void setPresupuestoEstimado(Double presupuestoEstimado) {
        this.presupuestoEstimado = presupuestoEstimado;
    }

    public String getFormaPagoPreferida() {
        return formaPagoPreferida;
    }

    public void setFormaPagoPreferida(String formaPagoPreferida) {
        this.formaPagoPreferida = formaPagoPreferida;
    }

    public Boolean getClienteFrecuente() {
        return clienteFrecuente;
    }

    public void setClienteFrecuente(Boolean clienteFrecuente) {
        this.clienteFrecuente = clienteFrecuente;
    }

    public String getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(String estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    @Override
    public String toString() {
        return "Cliente{" +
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
                ", tipoDocumento='" + tipoDocumento +
                ", numeroDocumento='" + numeroDocumento +
                ", fechaRegistro='" + fechaRegistro +
                ", tipoCliente='" + tipoCliente +
                ", proyectoInteresado='" + proyectoInteresado +
                ", presupuestoEstimado=" + presupuestoEstimado +
                ", formaPagoPreferida='" + formaPagoPreferida +
                ", clienteFrecuente=" + clienteFrecuente +
                ", estadoSolicitud='" + estadoSolicitud +
                ", comentarios='" + comentarios +
                '}';
    }
}
