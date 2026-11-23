package Q_Recursao;
import java.util.Scanner;

public class Q10_Recursao {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int k = sc.nextInt();
        int r = pot(x, k);
        System.out.println(r);

    }
    public static int pot(int x, int k){
        if (k <= 0){
            return 1;
        }
        return x * pot(x, k-1);
    }
}
