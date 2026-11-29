package pruebas_iterable.ejemplo6;

import pruebas_iterable.ejemplo6.models.Boveda;

public class Main {

    public static void main(String[] args) {

        int[] numeros = {1,2,3,4,5,6,7,8,9,10};

        Boveda boveda = new Boveda(numeros);

        boveda.aplicarATodos(numero -> System.out.println("El numero es: " + numero));

    }

}
