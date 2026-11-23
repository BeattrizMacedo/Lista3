package Q_Recursao;
import java.util.Scanner;

public class Q9_Recursao {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double n = sc.nextInt();
        double r = somaIn(n);
        System.out.println(r);


    }
    public static double somaIn(double n){
        if (n <= 1){
            return 1;
        }
        return 1/n + somaIn(n-1);

    }

}
