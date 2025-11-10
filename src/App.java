public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduzca un número: ");
        long numero = Long.parseLong(System.console().readLine());

        long Original = numero;
        int longitud = 0;

        while (Original > 0) {
            Original /=10;
            longitud++;
        }
        int ultimo = (int) numero % 10;
        long aux = numero /10;
        long solucion = ultimo * (long)Math.pow(10, longitud - 1)+ aux;
        System.out.printf("El número es %d", solucion);
    }
}
