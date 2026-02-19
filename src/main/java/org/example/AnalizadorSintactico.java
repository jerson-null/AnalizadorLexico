package org.example;

import java.util.List;

public class AnalizadorSintactico {
    private final List<Token> listaTokens;
    private int posicion;
    private Token tokenActual;

    public AnalizadorSintactico(List<Token> listaTokens) {
        this.listaTokens = listaTokens;
        this.posicion = 0;
        this.tokenActual = listaTokens.get(0);
    }

    private void consumir(TipoToken tipoEsperado) {
        if (tokenActual.getTipo() != tipoEsperado) {
            throw new RuntimeException(
                    "Error sintáctico: se esperaba " + tipoEsperado +
                            " pero se encontró '" + tokenActual.getValor() + "'"
            );
        }
        posicion++;
        tokenActual = (posicion < listaTokens.size())
                ? listaTokens.get(posicion)
                : new Token(TipoToken.FIN, "");
    }

    public double analizarE() {
        double resultado = analizarT();
        return analizarEPrima(resultado);
    }

    private double analizarEPrima(double valorIzquierdo) {
        if (tokenActual.getTipo() == TipoToken.SUMA) {
            consumir(TipoToken.SUMA);
            double valorDerecho = analizarT();
            return analizarEPrima(valorIzquierdo + valorDerecho);

        } else if (tokenActual.getTipo() == TipoToken.RESTA) {
            consumir(TipoToken.RESTA);
            double valorDerecho = analizarT();
            return analizarEPrima(valorIzquierdo - valorDerecho);
        }


        return valorIzquierdo;
    }

    private double analizarT() {
        double resultado = analizarF();
        return analizarTPrima(resultado);
    }

    private double analizarTPrima(double valorIzquierdo) {
        if (tokenActual.getTipo() == TipoToken.MULTIPLICACION) {
            consumir(TipoToken.MULTIPLICACION);
            double valorDerecho = analizarF();
            return analizarTPrima(valorIzquierdo * valorDerecho);

        } else if (tokenActual.getTipo() == TipoToken.DIVISION) {
            consumir(TipoToken.DIVISION);
            double valorDerecho = analizarF();
            if (valorDerecho == 0) {
                throw new RuntimeException("Error semántico: división por cero");
            }
            return analizarTPrima(valorIzquierdo / valorDerecho);
        }

        return valorIzquierdo;
    }

    private double analizarF() {
        if (tokenActual.getTipo() == TipoToken.PAREN_IZQ) {
            consumir(TipoToken.PAREN_IZQ);
            double resultado = analizarE();
            consumir(TipoToken.PAREN_DER);
            return resultado;

        } else if (tokenActual.getTipo() == TipoToken.NUMERO) {
            double numero = Double.parseDouble(tokenActual.getValor());
            consumir(TipoToken.NUMERO);
            return numero;

        } else {
            throw new RuntimeException(
                    "Error sintáctico: se esperaba un número o '(' pero se encontró '" +
                            tokenActual.getValor() + "'"
            );
        }
    }

    public void verificarFin() {
        if (tokenActual.getTipo() != TipoToken.FIN) {
            throw new RuntimeException(
                    "Error sintáctico: tokens inesperados al final de la expresión: '" +
                            tokenActual.getValor() + "'"
            );
        }
    }
}