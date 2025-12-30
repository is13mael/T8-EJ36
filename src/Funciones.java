public class Funciones {
    public static int[] filtraPrimos(int[] x){
        //Contar primos
        int contador = 0;
        for(int n : x){
            if (esPrimo(n)) {
                contador++;
            }
        }

        if (contador == 0) {
            return new int[]{-1};
        }

        //Creamos array de salida con el tamaño exacto
        int[] resultado = new int[contador];
        int idx = 0;

        for(int n : x){
            if (esPrimo(n)) {
                resultado[idx++] = n;
            }
        }
        return resultado;
    }

    public static boolean esPrimo(int n){
        if (n < 2) return false;
        for(int i = 2; i <= Math.sqrt(n); i++){
            if(n % i == 0) return false;
        }
        return true;
    }
}
