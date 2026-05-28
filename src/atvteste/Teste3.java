package atvteste;

public class Teste3 {
    public static void main(String[] args) {
        /*
        * Um desenvolvedor precisa criar um programa que exiba uma contagem regressiva a partir de um número N até 1. Ele implementou o código abaixo, mas percebeu que, ao inserir N = 5, o programa entra em um loop infinito. Analise o trecho de código e identifique a alteração lógica necessária para que o programa funcione corretamente.
        */

        int N = 5;
        while (N > 0) {
            System.out.println(N);
            N--; // N++; Linha a ser corrigida
        }
    }
}
