import java.util.Locale;
import java.util.Scanner;

public class ex01 {
    public static void main(String[] args) {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Quantos numeros voce vai digitar? ");
    int n = sc.nextInt();
    int[] vect = new int[n];

    for (int i = 0; i < n; i++) {
        System.out.print("Digite um numero: ");
        vect[i] = sc.nextInt();
    }

    System.out.println("Numeros Negativos:");

    for (int i = 0; i < n; i++){
        if (vect[i] < 0) {
           System.out.printf("%d\n", vect[i]); 
        }
    }
    

    sc.close();
    }
}
