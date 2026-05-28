package mapa.contabancaria;

public class ContaBancaria {
    String titular;
    double saldo;

    public void depositarValor(double valor) {
        saldo = saldo + valor;
    }

    public void sacarValor(double valor) {
        saldo = saldo - valor;
    }

    public void exibirSaldo() {
        System.out.println(titular);
        System.out.println(saldo);
    }
}
