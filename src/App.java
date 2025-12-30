
import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("¿Cúantos números deseas introducir? ");
        int n = Integer.parseInt(System.console().readLine());

        int[] datos = new int[n];

        for(int i = 0; i < n; i++){
            System.out.print("Introduce el número " + (i + 1) + ": " );
            datos[i] = Integer.parseInt(System.console().readLine());
        }

        System.out.println("Array introducido:");
        System.out.println(Arrays.toString(datos));

        //Filtramos los números primos
        int[] primos = Funciones.filtraPrimos(datos);

        System.out.println("Primos encontrados:");
        System.out.println(Arrays.toString(primos));
    }
}
