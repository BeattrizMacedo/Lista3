package Q_Recursao;
import java.util.Scanner;

public class Q7_Recursao {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int div =2;
        boolean r = primo(n, div);
        System.out.println(r);

    }
    public static boolean primo(int n, int div) {
        if(div == n){
            return true;
        }
        if(n % div == 0 || n <= 1){
            return false;
        }
        return primo(n, ++div);
    }
}
