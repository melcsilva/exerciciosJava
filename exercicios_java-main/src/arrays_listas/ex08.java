import java.util.Locale;
import java.util.Scanner;

public class ex08 {
    public static void main(String[] args) {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    int n, somapares, pares;
    double media;

    System.out.print("Quantos numeros voce vai digitar? ");
    n = sc.nextInt();

    int vect[] = new int[n];

    for (int i = 0; i < n; i++){
        System.out.print("Digite um numero: ");
        vect[i] = sc.nextInt();
    }

    pares = 0;
    somapares = 0;

    for (int i = 0; i < n; i++){
        if (vect[i] % 2 == 0){
            somapares += vect[i];
            pares++;
        }
    }

    if (pares == 0){
        System.out.println("NENHUM NUMERO PAR");
    }
    else {
        media = (double)somapares / pares;
        System.out.printf("MEDIA DOS PARES = %.1f\n", media);
    }

    sc.close();
    }
}
