import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random aleatorio = new Random();
        ArrayList<Integer> nuemro = new ArrayList();

        for (int i = 0; i < 100; i++) { // repetimos 100 veces
            int numero = aleatorio.nextInt(49) + 1; // genera un número entre 1 y 49
            nuemro.add(numero);
            System.out.println(numero);
        }

        int max = nuemro.get(0);
        int min = nuemro.get(0);
        int suma = 0;
        boolean mayor30 = false;
        boolean mayor45 = false;

        for (int numero : nuemro) {
            suma += numero;

            if (numero > max) max = numero;
            if (numero < min) min = numero;

            if (numero > 30) mayor30 = true;
            if (numero > 45) mayor45 = true;
        }
        System.out.println("¿Cual es el numero maximo?: " + max);
        System.out.println("¿Cual es el numero minimo?: " + min);
        System.out.println("¿Cuanto es la suma total?: " + suma);
        System.out.println("¿hay algun numero mayor que 30?: " + mayor30);
        System.out.println("¿hay algun numero mayor que 45?: " + mayor45);
    }
}