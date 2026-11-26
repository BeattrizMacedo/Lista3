package Q_Recursao;
import java.util.Scanner;

public class Q5_Recursao {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        System.out.println(decimalParaBinario(n));
    }

    public static String decimalParaBinario(int n){
        if (n == 0)
            return "0";
        if (n == 1)
            return "1";

        return decimalParaBinario(n / 2) + (n % 2);
    }
}