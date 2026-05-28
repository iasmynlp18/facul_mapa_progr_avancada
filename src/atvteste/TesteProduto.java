package atvteste;

public class TesteProduto {
    public static void main(String[] args) {
        Produto p1 = new Produto();
        p1.setNome("Caneta");

        Produto p2 = new Produto();
        p2.setNome("Lápis");

        Produto p3 = p1;
        p3.setNome("Borracha");

        System.out.println(p1.getNome());
    }
}
