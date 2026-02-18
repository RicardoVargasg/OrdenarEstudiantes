import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayList<Estudiante> lista = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);


        lista.add(new Estudiante("Isabel", 18));
        lista.add(new Estudiante("Jose Maria", 23));
        lista.add(new Estudiante("Alberto", 22));
        lista.add(new Estudiante("Beatriz", 19));

        System.out.println("¿Cómo quieres ordenar?");
        System.out.println("1. Por nombre");
        System.out.println("2. Por edad");
        int opcion = scanner.nextInt();

        if (opcion == 1) {

            Collections.sort(lista, new Comparator<Estudiante>() {

                @Override
                public int compare(Estudiante e1, Estudiante e2) {
                    return e1.getNombre().compareTo(e2.getNombre());
                }
            });

        } else if (opcion == 2) {

            Collections.sort(lista, new Comparator<Estudiante>() {
                @Override
                public int compare(Estudiante e1, Estudiante e2) {
                    return Integer.compare(e1.getEdad(), e2.getEdad());
                }
            });
        }

        System.out.println("\nLista ordenada:");
        for (Estudiante e : lista) {
            System.out.println(e);
        }

        scanner.close();
    }
}
