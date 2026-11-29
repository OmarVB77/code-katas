package pruebas_iterable.ejemplo5;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("--------------------------------------------");
        String[] canciones = {"Libre Soi", "Amor inmenso", "Perro a fuegote", "Aguan marina"};
        PlayList playList = new PlayList(canciones);

        for (String cancion : playList) {
            System.out.println(cancion);
        }


    }

}
