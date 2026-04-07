package operadores;

import java.util.Scanner;

public class CalcularAreaQuadrado {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);

        System.out.printf("Insira o lado do quadrado ");
        double lado = scanner.nextDouble();

        double area = lado * lado;

        System.out.printf("A área do quadrado é: %s ", area);
        scanner.close();
    }
}
