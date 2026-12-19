import java.io.Console;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

public class Ahorcado {
    private static final int MAX_FALLOS = 6;
    private static final int VICTORIAS_PARA_GANAR = 3;
    private static final int MAX_PARTIDAS = 5;

    private static final List<String> PALABRAS = List.of(
        "JAVA", "PROGRAMACION", "ORDENADOR",
        "SOFTWARE", "GITHUB", "CALIDAD", "METRICA"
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

    private enum ResultadoPartida {
        ADIVINADA,
        FALLOS_AGOTADOS,
        CANCELADA
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean salir = false;

        System.out.println("=================================");
        System.out.println("   EL JUEGO DEL AHORCADO v1.1");
        System.out.println("=================================");

        while (!salir) {
            mostrarMenu();
            String opcion = scanner.nextLine().trim().toUpperCase();

            switch (opcion) {
                case "1" -> jugarModoIndividual(scanner, random);
                case "2" -> jugarCompeticion(scanner);
                case "0", "SALIR" -> salir = true;
                default -> System.out.println("Opcion no valida. Elige 1, 2 o 0.");
            }
        }

        System.out.println("Gracias por jugar. ¡Hasta pronto!");
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\nMENU PRINCIPAL");
        System.out.println("1. Modo individual");
        System.out.println("2. Competicion entre dos jugadores");
        System.out.println("0. Salir");
        System.out.print("Elige una opcion: ");
    }

    private static void jugarModoIndividual(Scanner scanner, Random random) {
        String palabra = PALABRAS.get(random.nextInt(PALABRAS.size()));
        System.out.println("\n--- MODO INDIVIDUAL ---");
        ResultadoPartida resultado = jugarPartida(scanner, palabra, "Jugador");

        if (resultado == ResultadoPartida.CANCELADA) {
            System.out.println("Partida individual cancelada.");
        }
    }

    private static void jugarCompeticion(Scanner scanner) {
        String[] nombres = new String[2];
        int[] victorias = new int[2];

        System.out.println("\n--- COMPETICION AL MEJOR DE CINCO ---");
        nombres[0] = solicitarNombre(scanner, 1);
        nombres[1] = solicitarNombre(scanner, 2);

        int numeroPartida = 1;

        while (numeroPartida <= MAX_PARTIDAS
                && victorias[0] < VICTORIAS_PARA_GANAR
                && victorias[1] < VICTORIAS_PARA_GANAR) {
            int proponente = (numeroPartida - 1) % 2;
            int adivinador = 1 - proponente;

            System.out.println("\n=================================");
            System.out.println("PARTIDA " + numeroPartida + " DE " + MAX_PARTIDAS);
            System.out.println("Proponente: " + nombres[proponente]);
            System.out.println("Adivinador: " + nombres[adivinador]);
            System.out.println("=================================");

            String palabra = solicitarPalabraSecreta(nombres[proponente]);

            if (palabra == null) {
                System.out.println("Competicion cancelada. No se han modificado los puntos.");
                return;
            }

            ResultadoPartida resultado = jugarPartida(
                scanner, palabra, nombres[adivinador]);

            if (resultado == ResultadoPartida.CANCELADA) {
                System.out.println("Partida cancelada. No se otorgan puntos.");
                System.out.println("La competicion vuelve al menu sin finalizar.");
                return;
            }

            if (resultado == ResultadoPartida.ADIVINADA) {
                victorias[adivinador]++;
                System.out.println("Punto para " + nombres[adivinador] + ".");
            } else {
                victorias[proponente]++;
                System.out.println("Punto para " + nombres[proponente] + ".");
            }

            mostrarMarcador(nombres, victorias);
            numeroPartida++;
        }

        int ganador = victorias[0] > victorias[1] ? 0 : 1;

        System.out.println("\n=================================");
        System.out.println("GANADOR DE LA COMPETICION: " + nombres[ganador]);
        mostrarMarcador(nombres, victorias);
        System.out.println("=================================");
    }

    private static String solicitarNombre(Scanner scanner, int numeroJugador) {
        String nombre = "";

        while (nombre.isEmpty()) {
            System.out.print("Nombre del jugador " + numeroJugador + ": ");
            nombre = scanner.nextLine().trim();

            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacio.");
            }
        }

        return nombre;
    }

    private static String solicitarPalabraSecreta(String nombreProponente) {
        while (true) {
            System.out.println("\n" + nombreProponente
                + ", introduce la palabra sin que la vea el adversario.");
            String palabra = leerPalabraOculta(nombreProponente);

            if (palabra == null) {
                return null;
            }

            palabra = normalizarPalabra(palabra);

            if (esPalabraValida(palabra)) {
                System.out.println("Palabra registrada. Turno del adversario.");
                return palabra;
            }

            System.out.println("Palabra no valida. Usa solo letras, sin espacios ni numeros.");
        }
    }

    private static String leerPalabraOculta(String nombreProponente) {
        Console consola = System.console();

        if (consola != null) {
            char[] entrada = consola.readPassword(
                "%s, palabra secreta (entrada oculta): ", nombreProponente);
            return entrada == null ? null : new String(entrada);
        }

        JPasswordField campo = new JPasswordField(20);
        Object[] contenido = {
            nombreProponente + ", introduce la palabra secreta:",
            "No se mostrara mientras escribes.",
            campo
        };

        int opcion = JOptionPane.showConfirmDialog(
            null,
            contenido,
            "Palabra secreta",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (opcion != JOptionPane.OK_OPTION) {
            return null;
        }

        return new String(campo.getPassword());
    }

    private static ResultadoPartida jugarPartida(
            Scanner scanner, String palabra, String nombreAdivinador) {
        Set<Character> letrasIntroducidas = new LinkedHashSet<>();
        int fallos = 0;

        System.out.println("\n" + nombreAdivinador + ", intenta adivinar la palabra.");
        System.out.println("Escribe SALIR para cancelar la partida.");

        while (fallos < MAX_FALLOS && !palabraAdivinada(palabra, letrasIntroducidas)) {
            System.out.println("\n" + DIBUJOS[fallos]);
            System.out.println("Palabra: " + obtenerProgreso(palabra, letrasIntroducidas));
            System.out.println("Fallos: " + fallos + " de " + MAX_FALLOS);
            System.out.println("Letras usadas: " + letrasIntroducidas);
            System.out.print("Introduce una letra: ");

            String entrada = scanner.nextLine().trim();

            if (entrada.equalsIgnoreCase("SALIR")) {
                return ResultadoPartida.CANCELADA;
            }

            if (!esLetraValida(entrada)) {
                System.out.println("Entrada no valida. Introduce una unica letra.");
                continue;
            }

            char letra = normalizarLetra(entrada);

            if (!letrasIntroducidas.add(letra)) {
                System.out.println("Ya habias introducido esa letra. No pierdes un intento.");
                continue;
            }

            if (palabra.indexOf(letra) >= 0) {
                System.out.println("¡Correcto! La letra esta en la palabra.");
            } else {
                fallos++;
                System.out.println("Letra incorrecta. Se suma un fallo.");
            }
        }

        System.out.println("\n" + DIBUJOS[fallos]);

        if (palabraAdivinada(palabra, letrasIntroducidas)) {
            System.out.println("Palabra: " + obtenerProgreso(palabra, letrasIntroducidas));
            System.out.println("¡" + nombreAdivinador + " ha adivinado la palabra!");
            return ResultadoPartida.ADIVINADA;
        }

        System.out.println("Se agotaron los intentos. La palabra era: " + palabra);
        return ResultadoPartida.FALLOS_AGOTADOS;
    }

    private static boolean esLetraValida(String entrada) {
        return entrada != null
            && entrada.length() == 1
            && Character.isLetter(entrada.charAt(0));
    }

    private static boolean esPalabraValida(String palabra) {
        if (palabra == null || palabra.isEmpty()) {
            return false;
        }

        for (int i = 0; i < palabra.length(); i++) {
            if (!Character.isLetter(palabra.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    private static char normalizarLetra(String entrada) {
        return Character.toUpperCase(entrada.charAt(0));
    }

    private static String normalizarPalabra(String palabra) {
        StringBuilder resultado = new StringBuilder();
        String texto = palabra.trim();

        for (int i = 0; i < texto.length(); i++) {
            resultado.append(Character.toUpperCase(texto.charAt(i)));
        }

        return resultado.toString();
    }

    private static String obtenerProgreso(
            String palabra, Set<Character> letrasIntroducidas) {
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
            String palabra, Set<Character> letrasIntroducidas) {
        for (int i = 0; i < palabra.length(); i++) {
            if (!letrasIntroducidas.contains(palabra.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    private static void mostrarMarcador(String[] nombres, int[] victorias) {
        System.out.println("MARCADOR: "
            + nombres[0] + " " + victorias[0]
            + " - " + victorias[1] + " " + nombres[1]);
    }
}