package pruebas_iterable.ejemplo1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<String> listnum = new ArrayList<>();

        listnum.add("1");
        listnum.add("2");
        listnum.add("3");
        listnum.add("4");
        listnum.add("5");
        listnum.add("6");

        Iterator<String> iterador = listnum.iterator();

        while (iterador.hasNext()) {
            System.out.println(iterador.next());
        }

    }
}
