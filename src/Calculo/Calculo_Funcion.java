package Calculo;

import java.util.Scanner;

public class Calculo_Funcion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        double num1 = sc.nextDouble();
        System.out.print("Ingrese el segundo número: ");
        double num2 = sc.nextDouble();
        System.out.println("Seleccione operación: 1) Suma 2) Resta 3) Multiplicación 4) División");
        int opcion = sc.nextInt();
        double resultado = 0;
        if (opcion == 1) resultado = num1 + num2;
        if (opcion == 2) resultado = num1 - num2;
        if (opcion == 3) resultado = num1 * num2;
        if (opcion == 4) resultado = num1 / num2;
        System.out.println("Resultado: " + resultado);
    }
}
