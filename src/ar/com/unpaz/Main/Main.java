package ar.com.unpaz.Main;
import ar.com.unpaz.Model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Cliente> listClientes = new ArrayList<>();


        // Menu loop
        while (true) {
            mostrarMenu();
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    mostrarMenuCliente();
                    String opcionCliente = scanner.nextLine();
                    switch (opcionCliente) {
                        case "1":
                            crearCliente(listClientes, scanner);
                            break;
                        case "2":
                            mostrarClientes(listClientes);
                            break;
                        case "3":
                            buscarCliente(listClientes, scanner);
                            break;
                        case "4":
                            editarCliente(listClientes, scanner);
                            break;
                        case "5":
                            eliminarCliente(listClientes, scanner);
                            break;
                        case "6":
                            break;
                        default:
                            System.out.println("Opción inválida. Por favor, intente nuevamente.");
                    }
                    break;
                case "2":
                    mostrarMenuCuenta();
                    String opcionCuenta = scanner.nextLine();
                    switch (opcionCuenta) {
                        case "1":
                            crearCuentaParaCliente(listClientes, scanner);
                            break;
                        case "2":
                            buscarCuenta(listClientes, scanner);
                            break;
                        case "3":
                            editarCuenta(listClientes, scanner);
                            break;
                        case "4":
                            eliminarCuenta(listClientes, scanner);
                            break;
                        case "5":
                            break;
                        default:
                            System.out.println("Opción inválida. Por favor, intente nuevamente.");
                    }
                    break;
                case "3":
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción inválida. Por favor, intente nuevamente.");
            }
        }
        
        
    }

    private static void crearCliente(List<Cliente> listClientes, Scanner scanner) {
        System.out.println("-----Creacion de cliente-----");
        String nroCliente = "";
        while (true) {
            System.out.println("Ingrese el numero de cliente:");
            nroCliente = scanner.nextLine();
            if (verificarNumeroCliente(listClientes, nroCliente)) {
                break;
            }
        }
        
        System.out.println("Ingrese el nombre del cliente:");
        String nombre = scanner.nextLine();
        System.out.println("Ingrese el apellido del cliente:");
        String apellido = scanner.nextLine();
        System.out.println("Ingrese el DNI del cliente:");
        String dni = scanner.nextLine();
        // creo el contacto
        Contacto contacto = crearContacto(scanner);
        // creo el cliente con una cuenta vacia, luego le asigno la cuenta creada
        Cliente cliente = new Cliente(nroCliente, nombre, apellido, dni, contacto);
        // le tengo que pasar una lista para verificar internamente que el numero de cuenta no se repita, y el cliente para mostrar su nombre al crear la cuenta
        Cuenta cuenta = crearCuenta(scanner, cliente, listClientes);
        cliente.addCuenta(cuenta);
        listClientes.add(cliente);
        System.out.println("Cliente creado con exito.");
    } //esto me retorna un objeto cliente

    private static Contacto crearContacto(Scanner scanner){
        System.out.println("-----Ingrese los datos de Contacto-----");
        System.out.println("Ingrese la provincia:");
        String provincia = scanner.nextLine();
        System.out.println("Ingrese la ciudad:");
        String ciudad = scanner.nextLine();
        System.out.println("Ingrese la direccion:");
        String direccion = scanner.nextLine();
        System.out.println("Ingrese el email:");
        String email = scanner.nextLine();
        System.out.println("Ingrese el telefono:");
        String telefono = scanner.nextLine();
        Contacto contacto = new Contacto(provincia, ciudad, direccion, email, telefono);

        return contacto;
    } //esto me retorna un objeto contacto

    private static Cuenta crearCuenta(Scanner scanner,Cliente cliente, List<Cliente> clientes){
        System.out.println("-----Creacion de cuenta-----");

        String numeroCuenta = "";
        while (true) {
            System.out.println("Ingrese el numero de cuenta:");
            numeroCuenta = scanner.nextLine();
            if (verificarNumeroCuenta(clientes , numeroCuenta)) {
                break;
            }
        }
        System.out.println("Ingrese el saldo inicial:");
        double saldo = Double.parseDouble(scanner.nextLine());

        System.out.println("Cuenta "+ numeroCuenta + " del cliente " + cliente.getNombre() + " " + cliente.getApellido() + " creada con exito.");

        Cuenta cuenta = new Cuenta(numeroCuenta, saldo);
        return cuenta;
    } //esto me retorna un objeto cuenta


    private static void mostrarMenu() {
    System.out.println("========================================");
    System.out.println("   SISTEMA DE GESTIÓN BANCARIA");
    System.out.println("========================================");

    System.out.println("Seleccione una opción:\n");
    System.out.println("  1) Menu de clientes");
    System.out.println("  2) Menu de cuentas");
    System.out.println("  3) Salir");
    System.out.println("\n----------------------------------------");
/** 
    System.out.println("  1) Crear cliente");
    System.out.println("  2) Mostrar clientes");
    System.out.println("  3) Buscar cliente por N° de cliente");
    System.out.println("  4) Crear cuenta para un cliente");
    System.out.println("  5) Buscar cuenta por N° de cuenta");
    System.out.println("  6) Salir");
*/
    System.out.println("\n----------------------------------------");
    System.out.print("Opción elegida: ");
    }

    private static void mostrarMenuCliente() {
    System.out.println("========================================");
    System.out.println("   MENÚ DE CLIENTES");
    System.out.println("========================================");
    //logica de un crud
    System.out.println("Seleccione una opción:\n");
    System.out.println("  1) Crear cliente"); // ya esta
    System.out.println("  2) Mostrar clientes"); // ya esta
    System.out.println("  3) Buscar cliente por N° de cliente"); // ya esta
    System.out.println("  4) Editar cliente"); // ya esta
    System.out.println("  5) Eliminar cliente"); // ya esta
    System.out.println("  6) Volver al menú principal");

    System.out.println("\n----------------------------------------");
    System.out.print("Opción elegida: ");
    }


    private static void mostrarMenuCuenta() {
    System.out.println("========================================");
    System.out.println("   MENÚ DE CUENTAS");
    System.out.println("========================================");
    System.out.println("Seleccione una opción:\n");
    System.out.println("  1) Crear cuenta para un cliente"); // ya esta
    System.out.println("  2) Buscar cuenta por N° de cuenta"); // ya esta
    System.out.println("  3) Editar cuenta"); // ya esta
    System.out.println("  4) Eliminar cuenta"); // ya esta
    System.out.println("  5) Volver al menú principal");
    System.out.println("\n----------------------------------------");
    System.out.print("Opción elegida: ");
    }


    private static void eliminarCuenta(List<Cliente> clientes, Scanner scanner) {
        System.out.println("Ingrese el numero de cuenta a eliminar: ");
        String numeroDado = scanner.nextLine();
        for (Cliente cliente : clientes) {
            for (Cuenta cuenta : cliente.getCuentas()) {
                if (cuenta.getNumeroCuenta().equals(numeroDado)) {
                    cliente.getCuentas().remove(cuenta);
                    System.out.println("Cuenta eliminada con exito.");
                    return;
                }
            }
        }
        System.out.println("Cuenta no encontrada.");
    }

    private static void editarCuenta(List<Cliente> clientes, Scanner scanner) {
        System.out.println("Ingrese el numero de cuenta a editar: ");
        String numeroDado = scanner.nextLine();
        for (Cliente cliente : clientes) {
            for (Cuenta cuenta : cliente.getCuentas()) {
                if (cuenta.getNumeroCuenta().equals(numeroDado)) {
                    System.out.println("Cuenta encontrada. Ingrese los nuevos datos:");
                    System.out.println("Ingrese el nuevo saldo de la cuenta:");
                    double saldo = Double.parseDouble(scanner.nextLine());
                    // actualizo los datos de la cuenta
                    cuenta.setSaldo(saldo);
                    System.out.println("Cuenta actualizada con exito.");
                    return;
                }
            }
        }
        System.out.println("Cuenta no encontrada.");
    }


    private static void eliminarCliente(List<Cliente> clientes, Scanner scanner) {
        System.out.println("Ingrese el numero de cliente a eliminar: ");
        String numeroDado = scanner.nextLine();
        for (Cliente cliente : clientes) {
            if (cliente.getNroCliente().equals(numeroDado)) {
                clientes.remove(cliente);
                System.out.println("Cliente eliminado con exito.");
                return;
            }
        }
        System.out.println("Cliente no encontrado.");
    }

    private static void editarCliente(List<Cliente> clientes, Scanner scanner) {
        System.out.println("Ingrese el numero de cliente a editar: ");
        String numeroDado = scanner.nextLine();
        for (Cliente cliente : clientes) {
            if (cliente.getNroCliente().equals(numeroDado)) {
                System.out.println("Cliente encontrado. Ingrese los nuevos datos:");
                System.out.println("Ingrese el nuevo nombre del cliente:");
                String nombre = scanner.nextLine();
                System.out.println("Ingrese el nuevo apellido del cliente:");
                String apellido = scanner.nextLine();
                System.out.println("Ingrese el nuevo DNI del cliente:");
                String dni = scanner.nextLine();
                // creo el contacto
                Contacto contacto = crearContacto(scanner);
                // actualizo los datos del cliente
                cliente.setNombre(nombre);
                cliente.setApellido(apellido);
                cliente.setDni(dni);
                cliente.setContacto(contacto);
                System.out.println("Cliente actualizado con exito.");
                return;
            }
        }
        System.out.println("Cliente no encontrado.");
    }

    private static Cuenta buscarCuenta(List<Cliente> clientes, Scanner scanner) {
        System.out.println("Ingrese el numero de cuenta a buscar: ");
        String numeroDado = scanner.nextLine();
        for (Cliente cliente : clientes) {
            for (Cuenta cuenta : cliente.getCuentas()) {
                if (cuenta.getNumeroCuenta().equals(numeroDado)) {
                    System.out.println("Cuenta encontrada:");
                    System.out.println("Numero de cuenta: " + cuenta.getNumeroCuenta());
                    System.out.println("Saldo: " + cuenta.getSaldo());
                    System.out.println("Pertenece al cliente: " + cliente.getNombre() + " " + cliente.getApellido());
                    return cuenta;
                }
            }
        }
        System.out.println("Cuenta no encontrada.");
        return null;
    }

    private static void crearCuentaParaCliente(List<Cliente> clientes, Scanner scanner) {
        Cliente cliente = buscarCliente(clientes, scanner);
        if (cliente != null) {
            Cuenta cuenta = crearCuenta(scanner, cliente, clientes);
            cliente.addCuenta(cuenta);
            return;

        }
        System.out.println("No se pudo crear la cuenta porque el cliente no existe.");
        return;

    }


    private static boolean verificarNumeroCliente(List<Cliente> clientes, String numeroDado) {
        for (Cliente cliente : clientes) {
            if (cliente.getNroCliente().equals(numeroDado)) {
                System.out.println("El numero de cliente ya existe. Por favor, ingrese un numero diferente.");
                return false;
            }
        }
        return true;
    }

    private static boolean verificarNumeroCuenta(List<Cliente> clientes, String numeroDado) {
        for (Cliente cliente : clientes) {
            for (Cuenta cuenta : cliente.getCuentas()) {
                if (cuenta.getNumeroCuenta().equals(numeroDado)) {
                    System.out.println("El numero de cuenta ya existe en el sistema. Por favor, ingrese un numero diferente.");
                    return false; 
                }
            }
        }
        return true;
    }

    private static Cliente buscarCliente(List<Cliente> clientes, Scanner scanner) {
        System.out.println("Ingrese el numero de cliente a buscar: ");
        String numeroDado = scanner.nextLine();
        for (Cliente cliente : clientes) {
            if (cliente.getNroCliente().equals(numeroDado)) {
                mostrarDatos(cliente);
                return cliente;
            }
        }
        System.out.println("Cliente no encontrado.");
        return null;
    }
         
    private static void mostrarClientes(List<Cliente> clientes) {
        System.out.println("-----Lista de clientes-----");
        for (Cliente cliente : clientes) {
            mostrarDatos(cliente);
            System.out.println("-------------------------");
        }
    }

    private static void mostrarDatos(Cliente dato) {
    System.out.println("========================================");
    System.out.println("           DATOS DEL CLIENTE            ");
    System.out.println("========================================");

    System.out.printf("N° Cliente : %s%n", dato.getNroCliente());
    System.out.printf("Nombre     : %s %s%n", dato.getNombre(), dato.getApellido());
    System.out.printf("DNI        : %s%n", dato.getDni());

    System.out.println("\n----------- CONTACTO -------------------");
    System.out.printf("Provincia  : %s%n", dato.getContacto().getProvincia());
    System.out.printf("Ciudad     : %s%n", dato.getContacto().getCiudad());
    System.out.printf("Dirección  : %s%n", dato.getContacto().getDireccion());
    System.out.printf("Email      : %s%n", dato.getContacto().getEmail());
    System.out.printf("Teléfono   : %s%n", dato.getContacto().getTelefono());

    System.out.println("\n----------- CUENTAS --------------------");
    for (Cuenta cuenta : dato.getCuentas()) {
        System.out.println("----------------------------------------");
        System.out.printf("N° Cuenta  : %s%n", cuenta.getNumeroCuenta());
        System.out.printf("Saldo      : %s%n", cuenta.getSaldo());
    }

    System.out.println("========================================\n");
    }
}
