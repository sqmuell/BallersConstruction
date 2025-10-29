package org.example.utilidades;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private String url="jdbc:mysql://localhost:3306/ballers_construction_db";
    private String usuario="root";
    private String contrasena="";

    public Conexion() {
    }

    public Conexion(String url, String usuario, String contrasena) {
        this.url = url;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public Connection conectar(){
        try{
            Connection conexionBD= DriverManager.getConnection(this.url,this.usuario,this.contrasena);
            System.out.println("Se ha conectado correctamente");
            return conexionBD;
        }catch (SQLException error){
            System.out.println("Se ha producido un error en la conexion"+error.getMessage());
            return null;
        }
    }
}
