/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cajeroautomatico;

/**
 *
 * @author USUARIO
 */
import java.util.Scanner;
public class Cajeroautomatico {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int saldo = 1000000;
        int opcion;

        do {
            System.out.println("===== CAJERO AUTOMATICO =====");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar efectivo");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("Su saldo actual es: $" + saldo);
                    break;

                case 2:
                    System.out.print("Ingrese el monto a retirar: ");
                    int retiro = sc.nextInt();

                    if (retiro > saldo) {
                        System.out.println("Fondos insuficientes.");
                    } else if (retiro <= 0) {
                        System.out.println("Monto invalido.");
                    } else {
                        saldo -= retiro;
                        System.out.println("Retiro exitoso. Su nuevo saldo es: $" + saldo);
                    }
                    break;

                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion invalida, intente nuevamente.");
            }

        } while (opcion != 3);

        sc.close();
    }
    
}
