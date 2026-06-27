package club;

import java.util.Scanner;
import club.Socio.Tipo;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int op = 0;
        Club c = new Club();

        do {
            System.out.println("\n*** Menu del Club Social ***");
            System.out.println("1. Afiliar un socio al club.");
            System.out.println("2. Registrar una persona autorizada por un socio.");
            System.out.println("3. Pagar una factura.");
            System.out.println("4. Registrar un consumo en la cuenta de un socio");
            System.out.println("5. Aumentar fondos de la cuenta de un socio");
            System.out.println("6. Salir");
            System.out.print("Ingrese una opcion: ");

            try {
                op = Integer.parseInt(sc.next());
            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor ingresa un número válido para el menú.");
                continue; // Vuelve al inicio del ciclo sin ejecutar el switch
            }

            switch (op) {
                case 1: {
                    System.out.print("Ingrese la cédula: ");
                    String cedula = sc.next();
                    System.out.print("Ingrese el nombre: ");
                    String nombre = sc.next();

                    System.out.print("Ingrese el tipo de suscripción (1 para VIP, 2 para Regular): ");
                    String opcionTipo = sc.next();

                    Tipo tipoElegido;
                    if (opcionTipo.equals("1")) {
                        tipoElegido = Tipo.VIP;
                    } else {
                        tipoElegido = Tipo.REGULAR;
                    }

                    try {
                        c.afiliarSocio(cedula, nombre, tipoElegido);
                        System.out.println("Operación exitosa: Socio afiliado.");
                    } catch (Exception e) {
                        System.out.println("Error al afiliar: " + e.getMessage());
                    }
                } break;

                case 2: {
                    System.out.print("Ingrese la cédula: ");
                    String cedula = sc.next();
                    System.out.print("Ingrese el nombre: ");
                    String nombre = sc.next();

                    try {
                        c.agregarAutorizadoSocio(cedula, nombre);
                        System.out.println("Socio Autorizado correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error: Socio autorizado no agregado. " + e.getMessage());
                    }
                } break;

                case 3: {
                    System.out.print("Ingrese la cédula: ");
                    String cedula = sc.next();
                    System.out.print("Ingrese el indice de la factura: ");

                    try {
                        int facturas = Integer.parseInt(sc.next());
                        c.pagarFacturaSocio(cedula, facturas);
                        System.out.println("Pago realizado con éxito.");
                    } catch (NumberFormatException n) {
                        System.out.println("Error: El indice de la factura debe ser un número.");
                    } catch (Exception e) {
                        System.out.println("Error: No se pudo pagar la factura. " + e.getMessage());
                    }
                } break;

                case 4: {
                    System.out.print("Ingrese la cédula: ");
                    String cedula = sc.next();
                    System.out.print("Ingrese el nombre del cliente: ");
                    String nombre = sc.next();
                    System.out.print("Ingrese el concepto de la factura: ");
                    String concepto = sc.next();
                    System.out.print("Ingrese el valor de la factura: ");

                    try {
                        double valor = Double.parseDouble(sc.next());
                        c.registrarConsumo(cedula, nombre, concepto, valor);
                        System.out.println("Consumo registrado exitosamente.");
                    } catch (NumberFormatException num) {
                        System.out.println("Error de entrada: El valor que ingresó no es un número válido.");
                    } catch (Exception e) {
                        System.out.println("Error: No se registró el consumo. " + e.getMessage());
                    }
                } break;

                case 5: {
                    System.out.print("Ingrese la cédula: ");
                    String cedula = sc.next();
                    System.out.print("Ingrese el monto a aumentar: ");

                    try {
                        double monto = Double.parseDouble(sc.next());
                        c.aumentarFondosSocio(cedula, monto);
                        System.out.println("Operación exitosa: Fondos aumentados.");
                    } catch (NumberFormatException e) {
                        System.out.println("Error de entrada: Debes ingresar un número válido para el monto.");
                    } catch (Exception e) {
                        System.out.println("Error en la operación: " + e.getMessage());
                    }
                } break;

                case 6: {
                    System.out.println("Gracias por usar el sistema! :D");
                } break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }

        } while (op != 6);

    }
}