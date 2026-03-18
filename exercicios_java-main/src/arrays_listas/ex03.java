import java.util.Locale;
import java.util.Scanner;
import entities.People;

public class ex03 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n, menor;
        double alturatotal, alturamedia, percentualMenor;

        System.out.print("Quantas pessoas voce vai cadastrar? ");
        n = sc.nextInt();
        People[] vect = new People[n];

        for (int i = 0; i < n; i++){
            System.out.printf("Dados da %da pessoa:\n", i + 1);
            System.out.print("Nome: ");
            String name = sc.nextLine();
            sc.nextLine();
            System.out.print("Idade: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Altura: ");
            double height = sc.nextDouble();
            vect[i] = new People(name, age, height);
        }

        menor = 0;
        alturatotal = 0;

        for(int i = 0; i < n; i++) {
            if (vect[i].getAge() < 16) {
                menor++;
            }
            alturatotal += vect[i].getHeight();
        }

        alturamedia = alturatotal / n;
        percentualMenor = ((double)menor / n) * 100.0;
        
        System.out.printf("\nAltura media = %.2f\n", alturamedia);
	    System.out.printf("Pessoas com menos de 16 anos: %.1f%%\n", percentualMenor);

        for(int i = 0; i < n; i++){
            if (vect[i].getAge() < 16){
                System.out.printf("%s\n", vect[i].getName());
            }
        }
        sc.close();
    }
}
