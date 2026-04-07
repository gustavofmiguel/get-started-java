package estruturaCondicional;

import java.util.Scanner;

public class ClassificarIdade {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);

        System.out.println("insira a sua idade: ");
        var age = scanner.nextInt();

        if (age < 12){
            System.out.println("Você é uma criança");
        } else if (age < 18) {
            System.out.println("Você é um adolescente");
        } else if (age > 60){
            System.out.println("Você é um adulto");
        } else if (age >= 60){
            System.out.println("Você é idoso");
        }

    }
}
