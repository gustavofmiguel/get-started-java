package estruturaRepeticao;

import java.util.Scanner;

public class EstruturaRepeticao {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        for (int i = 0; i <= 100; i++){
            System.out.printf("%s \n", i);
        }

        System.out.println("---------");

        for (int j = 0; j <= 100; j+=2 ){
            System.out.printf("%s \n", j);
        }

        System.out.println("---------");

        for (int k = 0; k <= 100; k++){
            if (k % 2 == 0){
                continue;
            }
            System.out.printf("%s \n", k);
        };
    }
}
