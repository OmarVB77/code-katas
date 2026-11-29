package pruebas_iterable.ejemplo4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("--------------------------------------------");
        List<String> lista = new ArrayList<>();

        lista.add("Ana");
        lista.add("Ben");
        lista.add("Carlo");
        lista.add("Daniel");
        lista.add("Luis");
        lista.add("Alberto");

        lista.forEach(System.out::println);

        System.out.println("--------------------------------------------");
        // lista.forEach(nombre -> lista.remove(nombre)); Error

        Iterator<String> iterador = lista.iterator();

        while (iterador.hasNext()) {

            String elementoEliminado = iterador.next();

            if (elementoEliminado.startsWith("A")) {
                System.out.println("Eliminado: " +  elementoEliminado);
                iterador.remove();
            }
        }

        System.out.println("--------------------------------------------");
        lista.forEach(System.out::println);

    }

}
