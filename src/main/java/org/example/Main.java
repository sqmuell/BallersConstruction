package org.example;

import org.example.DAO.ClienteDAO;
import org.example.usuarios.Cliente;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        String usuarioAdmin = "Samu";
        String contrasenaAdmin = "123";

        System.out.println("===== SISTEMA CONSTRUCTORA BALLERS =====");
        System.out.print("Usuario: ");
        String usuario = sc.nextLine();
        System.out.print("Contraseña: ");
        String contrasena = sc.nextLine();

        if (usuario.equals(usuarioAdmin) && contrasena.equals(contrasenaAdmin)) {
            System.out.println("Inicio de sesión exitoso.");

            while (!salir) {
                System.out.println("\n===== MENÚ PRINCIPAL =====");
                System.out.println("1. Registrar Cliente");
                System.out.println("2. Salir");
                System.out.print("Seleccione una opción: ");
                int opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1:
                        registrarCliente(sc);
                        break;
                    case 2:
                        salir = true;
                        System.out.println("Cerrando sesión...");
                        break;
                    default:
                        System.out.println("Opción inválida, intente nuevamente.");
                }
            }

        } else {
            System.out.println("Usuario o contraseña incorrectos.");
        }
    }

    private static void registrarCliente(Scanner sc) {
        Cliente cliente = new Cliente();

        System.out.println("\n=== REGISTRO DE CLIENTE ===");
        System.out.print("Nombre: "); cliente.setNombre(sc.nextLine());
        System.out.print("Apellido: "); cliente.setApellido(sc.nextLine());
        System.out.print("Correo: "); cliente.setCorreo(sc.nextLine());
        System.out.print("Teléfono: "); cliente.setTelefono(sc.nextLine());
        System.out.print("Dirección: "); cliente.setDireccion(sc.nextLine());
        System.out.print("Usuario: "); cliente.setUsuario(sc.nextLine());
        System.out.print("Contraseña: "); cliente.setContrasena(sc.nextLine());
        cliente.setRol("Cliente");
        cliente.setActivo(true);
        System.out.print("Tipo de documento: "); cliente.setTipoDocumento(sc.nextLine());
        System.out.print("Número de documento: "); cliente.setNumeroDocumento(sc.nextLine());
        System.out.print("Fecha de registro (YYYY-MM-DD): "); cliente.setFechaRegistro(sc.nextLine());
        System.out.print("Tipo de cliente: "); cliente.setTipoCliente(sc.nextLine());
        System.out.print("Proyecto interesado: "); cliente.setProyectoInteresado(sc.nextLine());
        System.out.print("Presupuesto estimado: "); cliente.setPresupuestoEstimado(Double.parseDouble(sc.nextLine()));
        System.out.print("Forma de pago preferida: "); cliente.setFormaPagoPreferida(sc.nextLine());
        System.out.print("¿Cliente frecuente? (true/false): "); cliente.setClienteFrecuente(Boolean.parseBoolean(sc.nextLine()));
        System.out.print("Estado de solicitud: "); cliente.setEstadoSolicitud(sc.nextLine());
        System.out.print("Comentarios: "); cliente.setComentarios(sc.nextLine());

        ClienteDAO clienteDAO = new ClienteDAO();
        clienteDAO.registrarCliente(cliente);
    }
}