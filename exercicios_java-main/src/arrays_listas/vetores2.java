import java.util.Locale;
import java.util.Scanner;
import entities.Product;

public class vetores2 {
    public static void main(String[] args) {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite um numero inteiro: ");
    int n = sc.nextInt();
    Product[] vect = new Product[n];

    for (int i = 0; i < vect.length; i++) {
        sc.nextLine();
        System.out.print("Digite o nome do produto: ");
        String name = sc.nextLine();
        System.out.print("Digite o preco do produto: ");
        double price = sc.nextDouble();
        vect[i] = new Product(name, price);
    }

    double sum = 0.0;
        for (int i = 0; i < vect.length; i++){
        sum += vect[i].getPrice();
        }
        double avg = sum / n;

        System.out.printf("A media de preco dos produtos é de %.2f%n", avg);

    sc.close();
    }
}
