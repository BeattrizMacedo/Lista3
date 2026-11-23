package Q_Recursao;
import java.util.Scanner;

public class Q4_Recursao{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        long r = fatorial(n);
        System.out.println(r);

    }

    public static long fatorial(int n){
        if(n <= 1){
            return 1;
        }

        return n * fatorial(n-1);
    }
}