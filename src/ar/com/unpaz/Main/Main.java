package ar.com.unpaz.Main;
import ar.com.unpaz.Model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Cliente> clientes = new ArrayList<>();


        // Menu loop
        while (true) {
            mostrarMenu();
            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    crearCliente(clientes, scanner);
                    break;
                case "2":
                    mostrarClientes(clientes);
                    break;
                case "3":
                    buscarCliente(clientes, scanner);
                    break;
                case "4":
                    crearCuentaParaCliente(clientes, scanner);
                    break;
                case "5":
                    buscarCuenta(clientes, scanner);
                    break;
                case "6":
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción no válida. Por favor, ingrese una opción del 1 al 6.");
            }
        }
        
        
    }

    private static void crearCliente(List<Cliente> clientes, Scanner scanner) {
        System.out.println("-----Creacion de cliente-----");
        String nroCliente = "";
        while (true) {
            System.out.println("Ingrese el numero de cliente:");
            nroCliente = scanner.nextLine();
            if (verificarNumeroCliente(clientes, nroCliente)) {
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
        Cuenta cuenta = crearCuenta(scanner, cliente, clientes);
        cliente.addCuenta(cuenta);
        clientes.add(cliente);
        System.out.println("Cliente creado con exito.");
    } //esto me retorna un objeto cliente

    private static Contacto crearContacto(Scanner scanner){
        System.out.println("-----Creacion de contacto-----");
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

    System.out.println("  1) Crear cliente");
    System.out.println("  2) Mostrar clientes");
    System.out.println("  3) Buscar cliente por N° de cliente");
    System.out.println("  4) Crear cuenta para un cliente");
    System.out.println("  5) Buscar cuenta por N° de cuenta");
    System.out.println("  6) Salir");

    System.out.println("\n----------------------------------------");
    System.out.print("Opción elegida: ");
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

    private static void crearCuentaParaCliente(List<Cliente> clientes, Scanner sacaner) {
        Cliente cliente = buscarCliente(clientes, sacaner);
        if (cliente != null) {
            Cuenta cuenta = crearCuenta(sacaner, cliente, clientes);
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
