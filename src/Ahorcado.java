import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

public class Ahorcado {

    private static final int MAX_FALLOS = 6;

    private static final List<String> PALABRAS = List.of(
            "JAVA",
            "PROGRAMACION",
            "ORDENADOR",
            "SOFTWARE",
            "GITHUB",
            "CALIDAD",
            "METRICA"
    );

    private static final String[] DIBUJOS = {
            """
              +---+
              |   |
                  |
                  |
                  |
                  |
            =========""",
            """
              +---+
              |   |
              O   |
                  |
                  |
                  |
            =========""",
            """
              +---+
              |   |
              O   |
              |   |
                  |
                  |
            =========""",
            """
              +---+
              |   |
              O   |
             /|   |
                  |
                  |
            =========""",
            """
              +---+
              |   |
              O   |
             /|\\  |
                  |
                  |
            =========""",
            """
              +---+
              |   |
              O   |
             /|\\  |
             /    |
                  |
            =========""",
            """
              +---+
              |   |
              O   |
             /|\\  |
             / \\  |
                  |
            ========="""
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String palabra = PALABRAS.get(random.nextInt(PALABRAS.size()));
        Set<Character> letrasIntroducidas = new LinkedHashSet<>();
        int fallos = 0;

        System.out.println("=== JUEGO DEL AHORCADO ===");
        System.out.println("Adivina la palabra antes de cometer seis fallos.");
        System.out.println("Escribe SALIR si quieres terminar la partida.");

        while (fallos < MAX_FALLOS && !palabraAdivinada(palabra, letrasIntroducidas)) {
            System.out.println();
            System.out.println(DIBUJOS[fallos]);
            System.out.println();
            System.out.println("Palabra: " + obtenerProgreso(palabra, letrasIntroducidas));
            System.out.println("Letras utilizadas: " + letrasIntroducidas);
            System.out.println("Fallos: " + fallos + " de " + MAX_FALLOS);
            System.out.print("Introduce una letra: ");

            String entrada = scanner.nextLine().trim();

            if (entrada.equalsIgnoreCase("SALIR")) {
                System.out.println("Partida terminada por el jugador.");
                scanner.close();
                return;
            }

            if (!esLetraValida(entrada)) {
                System.out.println("Entrada no válida. Introduce una única letra.");
                continue;
            }

            char letra = normalizarLetra(entrada);

            if (letrasIntroducidas.contains(letra)) {
                System.out.println("Ya habías introducido la letra " + letra + ".");
                System.out.println("La repetición no consume un intento.");
                continue;
            }

            letrasIntroducidas.add(letra);

            if (palabra.indexOf(letra) >= 0) {
                System.out.println("¡Correcto! La palabra contiene la letra " + letra + ".");
            } else {
                fallos++;
                System.out.println("La palabra no contiene la letra " + letra + ".");
            }
        }

        System.out.println();
        System.out.println(DIBUJOS[fallos]);
        System.out.println();
        System.out.println("Palabra: " + palabra);

        if (palabraAdivinada(palabra, letrasIntroducidas)) {
            System.out.println("¡Enhorabuena! Has adivinado la palabra.");
        } else {
            System.out.println("Has agotado los seis intentos. Has perdido.");
        }

        scanner.close();
    }

    private static boolean esLetraValida(String entrada) {
        return entrada.length() == 1 && Character.isLetter(entrada.charAt(0));
    }

    private static char normalizarLetra(String entrada) {
        return entrada.toUpperCase(Locale.ROOT).charAt(0);
    }

    private static String obtenerProgreso(
            String palabra,
            Set<Character> letrasIntroducidas) {

        StringBuilder progreso = new StringBuilder();

        for (int i = 0; i < palabra.length(); i++) {
            char letra = palabra.charAt(i);

            if (letrasIntroducidas.contains(letra)) {
                progreso.append(letra);
            } else {
                progreso.append('_');
            }

            if (i < palabra.length() - 1) {
                progreso.append(' ');
            }
        }

        return progreso.toString();
    }

    private static boolean palabraAdivinada(
            String palabra,
            Set<Character> letrasIntroducidas) {

        for (int i = 0; i < palabra.length(); i++) {
            if (!letrasIntroducidas.contains(palabra.charAt(i))) {
                return false;
            }
        }

        return true;
    }
}
