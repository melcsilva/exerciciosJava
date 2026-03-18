import java.util.Locale;
import java.util.Scanner;

public class ex07 {
    public static void main(String[] args) {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    int n;
    double media;

    System.out.print("Quantos elementos vai ter o vetor? ");
    n = sc.nextInt();
    double vect[] = new double[n];

    for (int i = 0; i < n; i++){
        System.out.print("Digite uma nota: ");
        vect[i] = sc.nextDouble();
    }

    media = 0;

    for(int i = 0; i < n; i++) {
        media += vect[i] / n;
        System.out.printf("Media do vetor: %.3f\n", media);
    }
    System.out.println("Elementos abaixo da media:");

    for(int i = 0; i < n; i++) {
        if (vect[i] < media) {
        System.out.println(vect[i]);
        }
    }

    sc.close();
    }
}
