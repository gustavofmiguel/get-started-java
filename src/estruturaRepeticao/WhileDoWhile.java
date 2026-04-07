package estruturaRepeticao;

import java.util.Scanner;

public class WhileDoWhile {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        var name = "";
        while (true){
            System.out.println("Informe o nome: ");
            name = scanner.next();
            System.out.println(name);

            if (name.equalsIgnoreCase("exit")) break;
        }
    }
}
