public class DatosPrimitivos {
    public static void main(String[] args) {
        // Enteros
        byte b = 10;
        short s = 200;
        int i = 1000;
        long l = 100000L;

        // Decimales
        float f = 5.5f;
        double d = 99.99;

        // Caracter y booleano
        char c = 'A';
        boolean flag = true;

        // Operaciones
        int suma = i + s;
        double division = d / f;
        boolean comparacion = (i > s);

        // Mostrar resultados
        System.out.println("Byte: " + b);
        System.out.println("Short: " + s);
        System.out.println("Int: " + i);
        System.out.println("Long: " + l);
        System.out.println("Float: " + f);
        System.out.println("Double: " + d);
        System.out.println("Char: " + c);
        System.out.println("Boolean: " + flag);

        System.out.println("Suma (int+short): " + suma);
        System.out.println("División (double/float): " + division);
        System.out.println("Comparación (i > s): " + comparacion);
    }
}
