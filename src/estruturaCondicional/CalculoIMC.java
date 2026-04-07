package estruturaCondicional;

import java.util.Scanner;

public class CalculoIMC {
    public static void main(String[] args){

        var scanner = new Scanner(System.in);
        System.out.print("Insira sua altura: ");
        var altura = scanner.nextDouble();
        System.out.print("Insira seu peso: ");
        var peso = scanner.nextDouble();

        var value = peso / (altura * altura);
        System.out.printf("Seu IMC é: %.1f \n", value);

        if (value <= 18.5){
            System.out.println("Abaixo do peso");
        } else if (value < 25) {
            System.out.println("Peso ideal");
        } else if (value < 30) {
            System.out.println("Levemente acima do peso");
        } else if (value < 35) {
            System.out.println("Obesidade Grau 1");
        } else if (value < 40) {
            System.out.println("Obesidade Grau 2");
        } else {
            System.out.println("Obesidade Grau 3 (Mórbida)");
        }
    }
}
