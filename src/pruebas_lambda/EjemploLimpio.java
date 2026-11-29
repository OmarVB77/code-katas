package pruebas_lambda;

public class EjemploLimpio {
    public static void main(String[] args) {
        int m = 10;
        // 2. Escribimos la lambda usando nuestro molde
        Operacion suma = (a, b) -> a + b + m;


        // 3. La ejecutamos
        int resultado = suma.calcular(5, 3);
        System.out.println(resultado); // Imprime 8
    }
}
