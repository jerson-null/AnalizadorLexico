package org.example;

import java.util.ArrayList;
import java.util.List;

public class AnalizadorLexico {
    private final String entrada;
    private int posicion;

    public AnalizadorLexico(String entrada) {
        this.entrada = entrada;
        this.posicion = 0;
    }

    public List<Token> tokenizar() {
        List<Token> listaTokens = new ArrayList<>();

        while (posicion < entrada.length()) {
            char caracterActual = entrada.charAt(posicion);

            if (Character.isWhitespace(caracterActual)) {
                posicion++;
                continue;
            }

            if (Character.isDigit(caracterActual)) {
                StringBuilder numero = new StringBuilder();
                while (posicion < entrada.length() && Character.isDigit(entrada.charAt(posicion))) {
                    numero.append(entrada.charAt(posicion));
                    posicion++;
                }
                listaTokens.add(new Token(TipoToken.NUMERO, numero.toString()));
                continue;
            }

            switch (caracterActual) {
                case '+': listaTokens.add(new Token(TipoToken.SUMA,           "+")); break;
                case '-': listaTokens.add(new Token(TipoToken.RESTA,          "-")); break;
                case '*': listaTokens.add(new Token(TipoToken.MULTIPLICACION, "*")); break;
                case '/': listaTokens.add(new Token(TipoToken.DIVISION,       "/")); break;
                case '(': listaTokens.add(new Token(TipoToken.PAREN_IZQ,      "(")); break;
                case ')': listaTokens.add(new Token(TipoToken.PAREN_DER,      ")")); break;
                default:
                    throw new RuntimeException("Carácter no reconocido: '" + caracterActual + "'");
            }
            posicion++;
        }

        listaTokens.add(new Token(TipoToken.FIN, ""));
        return listaTokens;
    }
}