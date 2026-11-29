package pruebas_iterable.ejemplo5;

import java.util.Iterator;
import java.util.function.Consumer;

public class PlayList implements Iterable<String> {

    String[] canciones;

    public PlayList(String[] canciones) {
        this.canciones = canciones;
    }


    @Override
    public Iterator<String> iterator() {
        return new Itr();
    }

    private class Itr implements Iterator<String> {

        int cursor;
        int lastRet = -1;

        @Override
        public boolean hasNext() {
            return cursor < canciones.length;
        }

        @Override
        public String next() {
            int i = cursor;
            cursor++;
            return canciones[i];
        }

        @Override
        public void remove() {
            Iterator.super.remove();
        }

        @Override
        public void forEachRemaining(Consumer<? super String> action) {
            Iterator.super.forEachRemaining(action);
        }
    }
}
