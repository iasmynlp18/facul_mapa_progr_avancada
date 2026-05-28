package mapa.contabancaria;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();

        conta1.titular = "Mariana Silva";
        conta1.exibirSaldo();
        conta1.depositarValor(200.00);
        conta1.sacarValor(100.00);
        conta1.exibirSaldo();

        conta1.depositarValor(10);
        conta1.exibirSaldo();
        conta1.sacarValor(10);
        conta1.exibirSaldo();
    }
}
