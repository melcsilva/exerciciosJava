import java.util.Locale;
import java.util.Scanner;

public class ex05 {
    public static void main(String[] args) {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    int n, posicaomaior;
    double maior;

    System.out.print("Quantos numeros voce vai digitar? ");
    n = sc.nextInt();
    double vect[] = new double[n];

    for (int i = 0; i < n; i++){
        System.out.print("Digite um numero: ");
        vect[i] = sc.nextDouble();
    }

    maior = 0.0;
    posicaomaior = 0;

    for (int i = 0; i < vect.length; i++){
        if (vect[i] > maior){
            maior = vect[i];
            posicaomaior = i;
        }
    }

    // posicaomaior = 0;
    // for (int y = 0; y < vect.length; y++){
    //     if (vect[y] == maior){
    //         posicaomaior = y;
    //     }
    // }

    System.out.printf("MAIOR VALOR = %.1f%n", maior);
    System.out.println("POSICAO DO MAIOR: "+ posicaomaior);



    sc.close();
    }
}
