package Q_Recursao;
import java.util.Scanner;

public class Q8_Recursao {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int r = soma(n);
        System.out.println(r);


    }

    public static int soma(int n){
        if(n == 0){
            return 0;
        }
        return n + soma(n - 1);
    }
}
