import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.stream.Collectors;

public class lista1 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<String> list = new ArrayList<>();

        list.add("Geovanna");
        list.add("Vitória");
        list.add("Melissa");
        list.add("Milena");
        list.add("Mariana");
        list.add("Maria");

        list.add(2, "Gege");
        System.out.println(list.size());

        for (String x : list) {
            System.out.println(x);
        }

        System.out.println("-------------------------------");
        String name = list.stream().filter(x -> x.charAt(0) == 'M').findFirst().orElse(null);
        System.out.println(name);

        System.out.println("-------------------------------");
        List<String> result = list.stream().filter(x -> x.charAt(0) == 'M').collect(Collectors.toList());
        for (String x : result) {
            System.out.println(x);
        }

        System.out.println("-------------------------------");
        list.remove(3);
        list.removeIf(x -> x.charAt(0) == 'M');
        for (String x : list) {
            System.out.println(x);
        }

        System.out.println("-------------------------------");
        System.out.println("Index of Geovanna" + list.indexOf("Geovanna "));

        sc.close();
    }
}
