package Q_Ordenacao;
import java.util.Scanner;

public class Q2_Selection {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int s = sc.nextInt();
        int n;

        for (int i = 0; i < s; i++){
            n = sc.nextInt();
            double[] v = new double[n];

            for (int j = 0; j < n; j++){
                v[j] = sc.nextDouble();
            }

            selection(v);

            System.out.print("Precos ordenados da secao " + (i+1) + ": ");
            for (int j = 0; j < n; j++){
                System.out.printf("%.2f ", v[j]);
            }
            System.out.println();

            System.out.printf("Preco mais barato da secao " + (i+1) + ": %.2f%n", v[0]);
            System.out.printf("Preco mais caro da secao " + (i+1) + ": %.2f%n", v[n-1]);
        }
    }

    public static void selection(double[] v){
        int n = v.length;
        int max;
        double aux;

        for (int i = n - 1; i > 0; i--){
            max = i;
            for (int j = i - 1; j >= 0; j--){
                if (v[j] > v[max]){
                    max = j;
                }
            }
            if (v[i] != v[max]){
                aux = v[i];
                v[i] = v[max];
                v[max] = aux;
            }
        }
    }
}