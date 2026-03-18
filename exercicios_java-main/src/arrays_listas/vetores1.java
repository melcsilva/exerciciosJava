
import java.util.Locale;
import java.util.Scanner;

public class vetores1 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero inteiro");
        int n = sc.nextInt();
        double[] vect = new double[n];

        for (int i = 0; i < n; i++) {
            vect[i] = sc.nextDouble();
        }

        double sum = 0.0;
        for (int i = 0; i < n; i++){
            sum += vect[i];
        }
        double avg = sum / n;

        System.out.printf("A media de altura dessas pessoas é de %.2f%n", avg);

        sc.close();
    }
}