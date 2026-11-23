package Q_Recursao;
import java.util.Scanner;

public class Q6_Recursao {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Base: ");
        int x = sc.nextInt();
        System.out.print("Expoente: ");
        int n = sc.nextInt();
        int r = potencia(x,n);

        System.out.println(r);
    }
    public static int potencia(int x, int n){
        if (n <= 0)
            return 1;
        return x * potencia(x, n-1);
    }
}
