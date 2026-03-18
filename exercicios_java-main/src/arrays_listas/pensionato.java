import java.util.Locale;
import java.util.Scanner;
import entities.Rooms;

public class pensionato {
    public static void main(String[] args) {

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    int n;
    Rooms[] vect = new Rooms[10];

    System.out.print("Quantos quartos serao alugados? ");
    n = sc.nextInt();

    for (int i = 1; i <= n; i++) {
        System.out.println();
        System.out.println("Aluguel #" + i + ":");
        System.out.print("Nome: ");
        sc.nextLine();
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.next();
        System.out.print("Quarto: ");
        int roomNumber = sc.nextInt();

        vect[roomNumber] = new Rooms(name, email);
    }
    System.out.println();
    System.out.println("Quartos ocupados: ");

    for (int i = 0; i < 10; i++){
        if (vect[i] != null){
            System.out.println(i + ": " + vect[i]);
        }
    }


    sc.close();
    }
}
