import java.util.Scanner;


public class AmigoInvisible {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("¿Cuántos amigos entran en el juego?");
        int numAmigos = sc.nextInt();
        sc.nextLine();

        String[] amigos = new String[numAmigos];

        // Pedir nombres
        for (int i = 0; i < numAmigos; i++) {
            System.out.println("Introduce el nombre del amigo " + (i + 1) + ":");
            amigos[i] = sc.nextLine();
        }

        // Mostrar parejas
        System.out.println("\nLas parejas obtenidas son:");
        for (int i = 0; i < numAmigos; i++) {

            int siguiente = (i + 1) % numAmigos;
            System.out.println(amigos[i] + " -> " + amigos[siguiente]);
        }

        sc.close();
    }
}
