package Q_Recursao;
import java.util.Scanner;

public class Q11_Recursao {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        System.out.println(tribonacci(n));
    }

    public static int tribonacci(int n){
        if (n == 0 || n == 1)
            return 0;
        if (n == 2)
            return 1;

        return tribonacci(n-1) + tribonacci(n-2) + tribonacci(n-3);
    }
}