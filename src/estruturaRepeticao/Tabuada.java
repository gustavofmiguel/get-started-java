package estruturaRepeticao;

import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args){

        var scanner = new Scanner(System.in);

        System.out.print("Insira um valor para saber a tabuada: ");
        var value = scanner.nextInt();

        for (int i = 0; i <= 10; i++){
            System.out.printf("%s X %s = %s \n", value, i, value * i);
        }
    }
}
