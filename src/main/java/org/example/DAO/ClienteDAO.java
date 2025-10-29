package org.example.DAO;

import org.example.usuarios.Cliente;
import org.example.utilidades.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ClienteDAO {

    public void registrarCliente(Cliente datosCliente){
        String sql = "INSERT INTO cliente(nombre, apellido, correo, telefono, direccion, usuario, contrasena, rol, activo, tipo_documento, numero_documento, fecha_registro, tipo_cliente, proyecto_interesado, presupuesto_estimado, forma_pago_preferida, cliente_frecuente, estado_solicitud, comentarios) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Conexion conexion = new Conexion();

        try{
            Connection conectar=conexion.conectar();
            PreparedStatement consulta = conectar.prepareStatement(sql);

            consulta.setString(1, datosCliente.getNombre());
            consulta.setString(2, datosCliente.getApellido());
            consulta.setString(3, datosCliente.getCorreo());
            consulta.setString(4, datosCliente.getTelefono());
            consulta.setString(5, datosCliente.getDireccion());
            consulta.setString(6, datosCliente.getUsuario());
            consulta.setString(7, datosCliente.getContrasena());
            consulta.setString(8, datosCliente.getRol());
            consulta.setBoolean(9, datosCliente.getActivo());
            consulta.setString(10, datosCliente.getTipoDocumento());
            consulta.setString(11, datosCliente.getNumeroDocumento());
            consulta.setString(12, datosCliente.getFechaRegistro());
            consulta.setString(13, datosCliente.getTipoCliente());
            consulta.setString(14, datosCliente.getProyectoInteresado());
            consulta.setDouble(15, datosCliente.getPresupuestoEstimado());
            consulta.setString(16, datosCliente.getFormaPagoPreferida());
            consulta.setBoolean(17, datosCliente.getClienteFrecuente());
            consulta.setString(18, datosCliente.getEstadoSolicitud());
            consulta.setString(19, datosCliente.getComentarios());
            consulta.executeUpdate();

            System.out.println("El usuario se ha guardado correctamente");

        }catch(SQLException error) {
            System.out.println("Se ha producido un error guardando el usuario " + error.getMessage());
        }
    }
}
