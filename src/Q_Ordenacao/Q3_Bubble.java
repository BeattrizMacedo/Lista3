package Q_Ordenacao;
import java.util.Arrays;
import java.util.Scanner;

public class Q3_Bubble {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] v = new int[n];
        for (int i = 0; i < n; i++){
            v[i] = sc.nextInt();
        }
        bubble(v);
    }
    public static void bubble(int[] v){
        int n = v.length;
        int aux;
        for (int fim = n -1; fim > 0; fim--){
            for (int i = 0; i < fim ; i ++) {
                if ( v [ i ] > v [ i +1]) {
                    aux = v [ i ];
                    v [ i ] = v [ i +1];
                    v [ i +1] = aux;
                }
            }
        }
        System.out.println("Avaliacoes ordenadas: "+ Arrays.toString(v));
        System.out.println("Melhor avaliacao:" + v[n -1]);
        System.out.println("Pior avaliacao: " + v[0]);
    }
}
