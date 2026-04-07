package estruturaCondicional;

import java.util.Scanner;

public class NumeroPareImpares {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);

        System.out.print("Insira um número: ");
        var value1 = scanner.nextInt();
        System.out.print("Insira um número maior que o primeiro: ");
        var value2 = scanner.nextInt();

        if (value2 < value1){
        System.out.println("Insira somente um valor maior que o primeiro");
        }

        System.out.print("Escolha (1) para números impares e (2) para números pares: ");
        var option = scanner.nextInt();

        switch (option){
            case 1:
                System.out.print("Número impares \n");
                for (int i = value2; i >= value1; i--){
                    if (i % 2 != 0) {
                        System.out.printf("%s \n", i);
                    }
                }
                break;
            case 2:
                System.out.print("Número Pares \n");
                for (int i = value2; i >= value1; i--) {
                    if (i % 2 == 0) {
                        System.out.printf("%s \n", i);
                    }
                }
                break;
            default:
                System.out.println("Opção Inválida");
        }

    }
}
