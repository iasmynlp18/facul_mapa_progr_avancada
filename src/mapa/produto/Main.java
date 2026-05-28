package mapa.produto;

public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto();

        produto1.setNome("Arroz");
        produto1.setPreco(24.00);

        System.out.println(produto1.getNome());
        System.out.println(produto1.getPreco());
    }
}
