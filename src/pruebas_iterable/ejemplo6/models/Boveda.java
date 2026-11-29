package pruebas_iterable.ejemplo6.models;

import pruebas_iterable.ejemplo6.consumer.Accion;

public class Boveda {

    int[] numeros;

    public Boveda(int [] numeros) {
        this.numeros = numeros;
    }

    public void aplicarATodos(Accion<Integer> accionador){
        for(int numero : this.numeros){
            accionador.ejecutar(numero);
        }
    }

}
