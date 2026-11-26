package Q_Ordenacao;
import java.util.Arrays;
import java.util.Scanner;

public class Q1_Insertion {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int p = sc.nextInt();
        int n;

        for (int i = 0; i < p; i++){
            n = sc.nextInt();
            int[] v = new int[n];
            for (int j = 0; j < n; j++){
                v[j]= sc.nextInt();
            }
            Insertion(v);
            System.out.println("Vendas ordenadas do produto " + (i+1) + Arrays.toString(v));
            System.out.println("Mediana das vendas do produto " + 1 + mediana(v, n));
        }

    }
    public static void Insertion(int[] v){
        int n = v.length;
        int i, aux, j = 1;
        while (j < n){
            aux = v[j];
            i = j - 1;
            while ((i >= 0) && (v[i] > aux)){
                v[i + 1] = v[i];
                i = i - 1;
            }
            v[i + 1] = aux;
            j = j + 1;
        }
    }
    public static double mediana(int[] v, int n){
        if (n % 2 == 0){
            return ((double) v[n / 2 - 1] + v[n / 2]) / 2.0;
        }
        return v[n / 2];
    }
}
