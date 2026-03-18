import java.util.Locale;
import java.util.Scanner;

public class ex04 {
    public static void main(String[] args) {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    int n, qtdpares;
    System.out.print("Quantos numeros voce vai digitar? ");
    n = sc.nextInt();
    int[] vect = new int[n];

    for (int i = 0; i < n; i++){
        System.out.print("Digite um numero: ");
        vect[i] = sc.nextInt();
    }

    System.out.println("NUMEROS PARES: ");

    qtdpares = 0;
    for (int i = 0; i < n; i++){
        if (vect[i] % 2 == 0){
            qtdpares++;
            System.out.printf("%d\n", vect[i]);
        }
    }

    System.out.printf("QUANTIDADE DE PARES: %d\n", qtdpares);

    sc.close();
    }
}
