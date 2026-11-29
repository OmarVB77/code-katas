package pruebas_iterable.ejemplo2;

import java.util.ArrayList;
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

        listnum.forEach(s -> System.out.println(s));

        listnum.forEach(System.out::println);


    }
}
