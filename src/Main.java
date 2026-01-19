import java.util.Scanner;
import java.util.Random;


public class Main {
    public static void main(String[] args) {
        ejercicio6();
    }

    public static void ejercicio6() {
    int aleatorio = new Random().nextInt(10) + 1;
    boolean acertado = false;
    Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa un número");
        while (!acertado) {
        int numUsuario = sc.nextInt();
        if (numUsuario == aleatorio) {
            System.out.println("Has acertado");
            acertado = true;
        } else {
            System.out.println("No has acertado");
        }
    }
}


    public static void ejercicio7() {

                int a = 3;
                while (a <= 50 ) {
                    System.out.println(a);
                    a += 3;
                }
            }
        }


