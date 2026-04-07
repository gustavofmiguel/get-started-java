package operadores;

import java.util.Scanner;

public class CalculoAreaRetangulo {

    public static void main(String[] args){
        var scanner = new Scanner(System.in);

        System.out.printf("Insira a base do retângulo ");
        var base = scanner.nextDouble();
        System.out.printf("Insira a altura do retângulo ");
        var altura = scanner.nextDouble();

        var area = base * altura;

        System.out.printf("A área do retangulo é %s", area);
    }
}
