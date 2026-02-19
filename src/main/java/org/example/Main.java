package org.example;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void analizar(String expresion) {
        System.out.println("─────────────────────────────────────");
        System.out.println("Expresión : " + expresion);

        try {
            AnalizadorLexico analizadorLexico = new AnalizadorLexico(expresion);
            List<Token> listaTokens = analizadorLexico.tokenizar();

            AnalizadorSintactico analizadorSintactico = new AnalizadorSintactico(listaTokens);
            double resultado = analizadorSintactico.analizarE();

            analizadorSintactico.verificarFin();

            System.out.println("Estado    : Expresión válida");

            if (resultado == Math.floor(resultado) && !Double.isInfinite(resultado)) {
                System.out.println("Resultado : " + (int) resultado);
            } else {
                System.out.printf("Resultado : %.4f%n", resultado);
            }

        } catch (RuntimeException excepcion) {
            System.out.println("Estado    : Error sintáctico en la expresión");
            System.out.println("Detalle   : " + excepcion.getMessage());
        }
    }

    public static void main(String[] argumentos) {
        System.out.println("═════════════════════════════════════");
        System.out.println("  ANALIZADOR SINTÁCTICO ARITMÉTICO  ");
        System.out.println("═════════════════════════════════════");

        analizar("(3 + 5) * 2");
        analizar("3 + * 5");
        analizar("10 / 2 + 3");
        analizar("(4 + 6) * (2 - 1)");
        analizar("7 / 0");
        analizar("((3))");
        analizar("3 +");

        System.out.println("\n═════════════════════════════════════");
        System.out.println("  MODO INTERACTIVO");
        System.out.println("  (escribe 'salir' para terminar)");
        System.out.println("═════════════════════════════════════");

        Scanner lector = new Scanner(System.in);
        String entradaUsuario;

        do {
            System.out.print("\nIngresa una expresión: ");
            entradaUsuario = lector.nextLine().trim();
            if (!entradaUsuario.equalsIgnoreCase("salir")) {
                analizar(entradaUsuario);
            }
        } while (!entradaUsuario.equalsIgnoreCase("salir"));

        System.out.println("\n¡Hasta luego!");
        lector.close();
    }
}