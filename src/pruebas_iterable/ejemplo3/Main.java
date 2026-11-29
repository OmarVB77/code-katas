package pruebas_iterable.ejemplo3;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Main {

    public static void main(String[] args) {

        Consumer<String> consumador = new Consumer<>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        };

        List<String> listnum = new ArrayList<>();

        listnum.add("1");
        listnum.add("2");
        listnum.add("3");
        listnum.add("4");
        listnum.add("5");
        listnum.add("6");

        listnum.forEach(consumador);

    }
}
