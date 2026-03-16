/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package Vista;

/**
 *
 * @author jeron
 */
import java.util.Scanner;

public class NumeroCapicua {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escriba el de tres cifras numero:");
        int numero = sc.nextInt();
        if (numero > 99 && numero <= 999) {

            int numero1 = numero / 100;
            int numero3 = numero % 10;

            if (numero1 == numero3) {
                System.out.println("El numero es capicua");
            } else {
                System.out.println("El numero no es capicua");
            }
        }
    }
}